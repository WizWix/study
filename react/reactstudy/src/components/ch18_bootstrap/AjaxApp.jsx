import axios from 'axios';
import { useEffect, useState } from 'react';

export function AjaxAppFetch() {
  const [users, setUsers] = useState([]);
  const [form, setForm] = useState({ name: '', email: '' });
  const [submitted, setSubmitted] = useState(null);

  useEffect(() => {
    fetch('https://jsonplaceholder.typicode.com/users')
      .then((res) => res.json())
      .then((data) => setUsers(data))
      .catch((err) => console.error('GET 에러:', err));
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    const res = await fetch('https://jsonplaceholder.typicode.com/posts', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form),
    });
    const data = await res.json();
    setSubmitted(data);
    setForm({ name: '', email: '' });
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>📡 Fetch GET & POST Demo</h1>
      <section>
        <h2>👥 사용자 목록 (GET)</h2>
        <ul>
          {users.map((u) => (
            <li key={u.id}>
              {u.name} ({u.email})
            </li>
          ))}
        </ul>
      </section>
      <hr />
      <section>
        <h2>📨 사용자 등록 (POST)</h2>
        <form onSubmit={handleSubmit}>
          <input name="name" placeholder="이름" />
          <input name="email" type="email" placeholder="이메일" />
          <button type="submit">전송</button>
        </form>
        {submitted && <p>✅ 전송된 데이터 ID: {submitted.id}</p>}
      </section>
    </div>
  );
}

export function AjaxAppAxios() {
  const [users, setUsers] = useState([]);
  const [form, setForm] = useState({ name: '', email: '' });
  const [submitted, setSubmitted] = useState(null);

  useEffect(() => {
    axios.get('https://jsonplaceholder.typicode.com/users')
      .then((res) => setUsers(res.data))
      .catch((err) => console.error('GET 에러:', err));
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await axios.post('https://jsonplaceholder.typicode.com/posts', form);
      setSubmitted(res.data);
      setForm({ name: '', email: '' });
    } catch (err) {
      console.error('POST 에러:', err)
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>📡 Axios GET & POST Demo</h1>
      <section>
        <h2>👥 사용자 목록 (GET)</h2>
        <ul>
          {users.map((u) => (
            <li key={u.id}>
              {u.name} ({u.email})
            </li>
          ))}
        </ul>
      </section>
      <hr />
      <section>
        <h2>📨 사용자 등록 (POST)</h2>
        <form onSubmit={handleSubmit}>
          <input name="name" placeholder="이름" />
          <input name="email" type="email" placeholder="이메일" />
          <button type="submit">전송</button>
        </form>
        {submitted && <p>✅ 전송된 데이터 ID: {submitted.id}</p>}
      </section>
    </div>
  );
}
