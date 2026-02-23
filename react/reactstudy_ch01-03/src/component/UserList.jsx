import { useState } from "react";

function UserList() {
  const [users, setUsers] = useState([
    { id: 1, name: '홍길동' },
    { id: 2, name: '김철수' }
  ]);
  const [newUser, setNewUser] = useState('');

  const handleAddUser = () => {
    if (newUser.trim() === '') return;
    const nextId = users.length ? users[users.length - 1].id + 1 : 1;
    const newUserObj = { id: nextId, name: newUser };
    setUsers([...users, newUserObj]);
    setNewUser('');
  };

  const handleRemoveUser = (id) => {
    const filtered = users.filter(user => user.id !== id);
    setUsers(filtered);
  };

  return (
    <div>
      <h1>사용자 목록 관리</h1>
      <input value={newUser} onChange={(e) => setNewUser(e.target.value)} placeholder="이름 입력" />
      <button onClick={handleAddUser}>추가</button>
      <ul>
        {users.map(u => (
          <li key={u.id}>
            {u.name}&nbsp;
            <button onClick={() => handleRemoveUser(u.id)}>삭제</button>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default UserList;
