import { Link, Route, Routes } from 'react-router-dom';

function Home() {
  return <h2>🏠 홈 페이지입니다</h2>;
}

function About() {
  return <h2>📖 소개 페이지입니다</h2>;
}

function Contact() {
  return <h2>📞 연락처 페이지입니다</h2>;
}

export function RouterDemo() {
  return (
    <div style={{ padding: 20, textAlign: 'center' }}>
      <header>
        <h1>📌 React Router Demo</h1>
        <nav>
          <Link to="/">홈</Link> | <Link to="/about">소개</Link> | <Link to="/contact">연락처</Link>
        </nav>
      </header>
      <hr />
      <main>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/about" element={<About />} />
          <Route path="/contact" element={<Contact />} />
        </Routes>
      </main>
    </div>
  );
}
