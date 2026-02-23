import axios from 'axios';
import React, { useCallback, useEffect, useState } from 'react';
import { BrowserRouter, Link, Navigate, Route, Routes, useNavigate, useParams } from 'react-router-dom';
import './BlogApp.css';

const api = axios.create({
  baseURL: 'http://localhost:4000',
});

export function BlogApp2() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <Blog />
      </AuthProvider>
    </BrowserRouter>
  );
}

const AuthContext = React.createContext(null);

function AuthProvider({ children }) {
  const auth = useAuth();
  return <AuthContext.Provider value={auth}>{children}</AuthContext.Provider>;
}

function useAuthContext() {
  return React.useContext(AuthContext);
}

function useAuth() {
  const [user, setUser] = useState(() => JSON.parse(localStorage.getItem('user')));
  const login = (user) => {
    localStorage.setItem('user', JSON.stringify(user));
    setUser(user);
  };
  const logout = () => {
    localStorage.removeItem('user');
    setUser(null);
  };

  return { user, login, logout };
}

function RequireAuth({ children }) {
  const { user } = useAuthContext();
  if (!user) return <Navigate to="/login" replace />;
  return children;
}

function Blog() {
  const { user, logout } = useAuthContext();
  const navigate = useNavigate();

  const handleLogout = useCallback(() => {
    logout();
    alert('로그아웃 되었습니다.');
    navigate('/');
  }, [logout, navigate]);

  return (
    <div className="App">
      <nav style={{ padding: '10px', borderBottom: '1px solid #ccc', marginBottom: '20px' }}>
        <Link to="/" style={{ marginRight: '10px' }}>
          홈
        </Link>
        {user ? (
          <>
            <span style={{ fontWeight: 'bold' }}>{user.name}님</span>
            <Link to="/write" style={{ marginLeft: '10px', marginRight: '10px' }}>
              글쓰기
            </Link>
            <button onClick={handleLogout}>로그아웃</button>
          </>
        ) : (
          <>
            <Link to="/login" style={{ marginRight: '10px' }}>
              로그인
            </Link>
            <Link to="/signup">회원가입</Link>
          </>
        )}
      </nav>

      <Routes>
        <Route path="/" element={<PostList />} />
        <Route path="/post/:id" element={<PostDetail user={user} />} />
        <Route
          path="/write"
          element={
            <RequireAuth>
              <PostForm user={user} />
            </RequireAuth>
          }
        />
        <Route
          path="/edit/:id"
          element={
            <RequireAuth>
              <PostForm user={user} isEdit />
            </RequireAuth>
          }
        />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
      </Routes>
    </div>
  );
}

// --- 1. 게시글 목록 페이지 ---
const PostList = () => {
  const [posts, setPosts] = useState([]);
  useEffect(() => {
    api
      .get('/posts')
      .then((res) => setPosts(res.data))
      .catch(() => alert('게시글을 불러오지 못했습니다.'));
  }, []);

  return (
    <div>
      <h2>최신 글 목록</h2>
      {posts.map((post) => (
        <div key={post.id} style={{ borderBottom: '1px dotted #ccc', padding: '10px' }}>
          <Link to={`/post/${post.id}`}>
            <h3>{post.title}</h3>
          </Link>
          <p>작성자: {post.author}</p>
        </div>
      ))}
    </div>
  );
};

// --- 2. 게시글 상세 페이지 ---
const PostDetail = ({ user }) => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [post, setPost] = useState(null);

  useEffect(() => {
    api.get(`/posts/${id}`).then((res) => setPost(res.data));
  }, [id]);

  const onDelete = () => {
    if (window.confirm('정말 삭제할까요?')) {
      api.delete(`/posts/${id}`).then(() => {
        alert('삭제되었습니다.');
        navigate('/');
      });
    }
  };

  if (!post) return <div>로딩 중...</div>;

  return (
    <div>
      <h2>{post.title}</h2>
      <p>작성자: {post.author}</p>
      <hr />
      <p>{post.content}</p>
      {user && user.id === post.authorId && (
        <div>
          <button onClick={() => navigate(`/edit/${id}`)}>수정</button>
          <button onClick={onDelete}>삭제</button>
        </div>
      )}
    </div>
  );
};

// --- 3. 글쓰기 및 수정 페이지 ---
const PostForm = ({ user, isEdit }) => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');

  useEffect(() => {
    if (isEdit && id) {
      api.get(`/posts/${id}`).then((res) => {
        setTitle(res.data.title);
        setContent(res.data.content);
      });
    }
  }, [isEdit, id]);

  const handleSubmit = (e) => {
    e.preventDefault();
    const postData = { title, content, author: user.name, authorId: user.id };

    if (isEdit) {
      api.put(`/posts/${id}`, postData).then(() => navigate(`/post/${id}`));
    } else {
      api.post('/posts', postData).then(() => navigate('/'));
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <h2>{isEdit ? '글 수정하기' : '새 글 쓰기'}</h2>
      <input value={title} onChange={(e) => setTitle(e.target.value)} placeholder="제목" required style={{ width: '100%' }} />
      <br />
      <textarea value={content} onChange={(e) => setContent(e.target.value)} placeholder="내용" required style={{ width: '100%', height: '200px', marginTop: '10px' }} />
      <br />
      <button type="submit" style={{ marginTop: '10px' }}>
        저장
      </button>
    </form>
  );
};

// --- 4. 로그인 페이지 ---
const Login = () => {
  const { login } = useAuthContext();
  const navigate = useNavigate();
  const [userId, setUserId] = useState('');
  const [password, setPassword] = useState('');

  const onLogin = (e) => {
    e.preventDefault();
    api.get(`/users?id=${userId}&password=${password}`).then((res) => {
      if (res.data.length > 0) {
        login(res.data[0]);
        navigate('/');
      } else {
        alert('아이디나 비밀번호가 틀립니다.');
      }
    });
  };

  return (
    <form onSubmit={onLogin}>
      <h2>로그인</h2>
      <input placeholder="아이디" value={userId} onChange={(e) => setUserId(e.target.value)} />
      <br />
      <input type="password" placeholder="비밀번호" value={password} onChange={(e) => setPassword(e.target.value)} />
      <br />
      <button type="submit">로그인</button>
    </form>
  );
};

// --- 5. 회원가입 페이지 ---
const Signup = () => {
  const navigate = useNavigate();
  const [formData, setFormData] = useState({ id: '', password: '', name: '' });

  const onSignup = (e) => {
    e.preventDefault();
    api.post('/users', formData).then(() => {
      alert('회원가입 완료!');
      navigate('/login');
    });
  };

  return (
    <form onSubmit={onSignup}>
      <h2>회원가입</h2>
      <input placeholder="아이디" onChange={(e) => setFormData({ ...formData, id: e.target.value })} />
      <br />
      <input type="password" placeholder="비밀번호" onChange={(e) => setFormData({ ...formData, password: e.target.value })} />
      <br />
      <input placeholder="이름" onChange={(e) => setFormData({ ...formData, name: e.target.value })} />
      <br />
      <button type="submit">가입하기</button>
    </form>
  );
};
