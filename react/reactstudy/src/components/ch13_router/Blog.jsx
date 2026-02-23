import { useEffect } from 'react';
import { createBrowserRouter, NavLink, Outlet, RouterProvider, useBlocker, useLocation, useNavigate, useParams, useSearchParams } from 'react-router-dom';

const router = createBrowserRouter([
  {
    path: '/',
    element: <RootLayout />,
    children: [
      { index: true, element: <Home /> },
      { path: 'about', element: <About /> },
      { path: 'info', element: <About /> },
      {
        path: 'profiles',
        element: <Profiles />,
        children: [
          { index: true, element: <div>사용자를 선택하세요</div> },
          { path: ':username', element: <Profile /> },
        ],
      },
      { path: 'history', element: <HistorySample /> },
      {
        path: '*',
        element: <NotFound />,
      },
    ],
  },
]);

const profileData = {
  velopert: {
    name: '김민준',
    desc: '리액트를 좋아하는 개발자',
  },
  gildong: {
    name: '홍길동',
    desc: '전래동화 흥부전의 주인공',
  },
};

export default function Blog() {
  return <RouterProvider router={router} />;
}

function NotFound() {
  return (
    <div>
      <h2>이 페이지는 존재하지 않습니다.</h2>
    </div>
  );
}

function Home() {
  return (
    <>
      <h1>홈</h1>
      <p>홈, 가장 먼저 보여지는 페이지.</p>
    </>
  );
}

function About() {
  const [searchParams] = useSearchParams();
  const showDetail = searchParams.get('detail') === 'true';
  return (
    <div>
      <h1>소개</h1>
      <p>이 프로젝트는 리액트 라우터 기초를 실습해보는 예제 프로젝트입니다.</p>
      {showDetail && <p>detail 값이 true로 설정됨</p>}
    </div>
  );
}

function Profile() {
  const { username } = useParams();
  const profile = profileData[username];
  if (!profile) return <div>존재하지 않는 사용자입니다.</div>;
  return (
    <div>
      <h3>
        {username}({profile.name})
      </h3>
      <p>{profile.desc}</p>
      <WithRouterSample />
    </div>
  );
}

function Profiles() {
  return (
    <div>
      <h3>사용자 목록</h3>
      <ul>
        {Object.keys(profileData).map((user) => (
          <li key={user}>
            <NavLink to={`/profiles/${user}`}>{user}</NavLink>
          </li>
        ))}
        <li>
          <NavLink to="/profiles/azeroth">azeroth</NavLink>
        </li>
      </ul>
      <hr />
      <Outlet />
    </div>
  );
}

function RootLayout() {
  return (
    <>
      <nav>
        <ul>
          <li>
            <NavLink to="/">홈</NavLink>
          </li>
          <li>
            <NavLink to="/about">소개</NavLink>
          </li>
          <li>
            <NavLink to="/profiles">프로필</NavLink>
          </li>
          <li>
            <NavLink to="/history">History 예제</NavLink>
          </li>
        </ul>
      </nav>
      <hr />
      <Outlet />
    </>
  );
}

function WithRouterSample() {
  const location = useLocation();
  const params = useParams();
  const navigate = useNavigate();

  return (
    <div>
      <h1>location</h1>
      <textarea value={JSON.stringify(location, null, 2)} rows={7} style={{ width: '50%' }} readOnly={true} />
      <h1>params</h1>
      <textarea value={JSON.stringify(params, null, 2)} rows={7} style={{ width: '50%' }} readOnly={true} />
      <h1>history</h1>
      <button onClick={() => navigate('/')}>Home</button>
    </div>
  );
}

function HistorySample() {
  const navigate = useNavigate();
  const blocker = useBlocker(({ currentLocation, nextLocation }) => currentLocation.pathname !== nextLocation.pathname);

  useEffect(() => {
    if (blocker.state === 'blocked') {
      const proceed = window.confirm('Really?');
      if (proceed) blocker.proceed();
      else blocker.reset();
    }
  }, [blocker]);

  return (
    <div>
      <button onClick={() => navigate(-1)}>Go Back</button>
      <button onClick={() => navigate('/')}>Go Home</button>
    </div>
  );
}
