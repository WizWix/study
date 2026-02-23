import { useEffect, useState } from 'react';

export function AjaxApp2Fetch() {
  const [posts, setPosts] = useState([]);
  const [editPost, setEditPost] = useState({ id: null, title: '', body: '' });

  useEffect(() => {
    fetch('https://jsonplaceholder.typicode.com/posts')
      .then((res) => res.json())
      .then((data) => setPosts(data.slice(0, 10)));
  }, []);

  const handleUpdate = async () => {
    try {
      const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${editPost.id}`, {
        method: 'PUT',
        body: JSON.stringify(editPost),
        headers: { 'Content-type': 'application/json; charset=UTF-8' },
      });
      if (res.ok) {
        const updatedData = await res.json();
        setPosts(posts.map((p) => (p.id === editPost.id ? updatedData : p)));
        setEditPost({ id: null, title: '', body: '' });
        alert('수정 완료!');
      }
    } catch (err) {
      console.error('PUT 에러:', err);
    }
  };
  const handleDelete = async (id) => {
    try {
      const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`, {
        method: 'DELETE',
      });
      if (res.ok) {
        setPosts(posts.filter((p) => p.id !== id));
        alert('삭제 완료!');
      }
    } catch (err) {
      console.error('DELETE 에러:', err);
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>🛠️ PUT & DELETE 예제</h1>
      <ul>
        {posts.map((p) => (
          <li key={p.id} style={{ marginBottom: 20, borderBottom: '1px solid #ccc' }}>
            {editPost.id === p.id ? (
              <>
                <input value={editPost.title} onChange={(e) => setEditPost({ ...editPost, title: e.target.value })} style={{ display: 'block', width: '100%', marginBottom: 5 }} />
                <textarea value={editPost.body} onChange={(e) => setEditPost({ ...editPost, body: e.target.value })} style={{ display: 'block', width: '100%', marginBottom: 5 }} />
                <p>
                  <button onClick={handleUpdate}>✏️ 수정 완료</button>
                  <button onClick={() => setEditPost({ id: null, title: '', body: '' })}>❌ 취소</button>
                </p>
              </>
            ) : (
              <>
                <p>
                  <b>{p.title}</b>
                </p>
                <p>{p.body}</p>
                <p>
                  <button onClick={() => setEditPost({ id: p.id, title: p.title, body: p.body })}>✏️ 수정</button>
                  <button onClick={() => handleDelete(p.id)}>🗑 삭제</button>
                </p>
              </>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}
