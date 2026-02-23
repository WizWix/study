import { useState } from 'react';

function Ch04EventStudy() {
  const [form, setForm] = useState({
    username: '',
    message: '',
  });
  const { username, message } = form;

  const onChange = (e) => {
    const { name, value } = e.target;
    setTimeout(() => console.log(`Input ${name} changed to ${value}`), 500);
    const nextForm = {
      ...form,
      [name]: value,
    };
    setForm(nextForm);
  };

  const onClick = () => {
    alert(username + ': ' + message);
    setForm({
      username: '',
      message: '',
    });
  };

  const onKeyPress = (e) => {
    if (e.key === 'Enter') onClick();
  };

  return (
    <>
      <h1>이벤트 연습</h1>
      <input name="username" placeholder="사용자명" value={username} onChange={onChange} onKeyDown={onKeyPress} />
      <input name="message" placeholder="메시지" value={message} onChange={onChange} onKeyDown={onKeyPress} />
      <button onClick={onClick}>확인</button>
    </>
  );
}

export default Ch04EventStudy;
