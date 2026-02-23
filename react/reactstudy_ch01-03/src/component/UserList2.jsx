import { useState } from "react";

function UserList2() {
  const [users, setUsers] = useState([]);
  const [input, setInput] = useState('');

  const handleAddUser = () => {
    if (input.trim()) {
      setUsers(prev => [...prev, input]);
      setInput('');
    }
  };

  const handleRemoveUser = (indexToRemove) => {
    setUsers(prev => prev.filter((_, index) => index !== indexToRemove));
  };

  return (
    <div>
      <h1>사용자 목록 관리 2</h1>
      <input value={input} onChange={(e) => setInput(e.target.value)} placeholder="이름 입력" />
      <button onClick={handleAddUser}>추가</button>
      <ul>
        {users.map((user, idx) => (
          <li key={idx}>
            {user}&nbsp;
            <button onClick={() => handleRemoveUser(idx)}>삭제</button>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default UserList2;
