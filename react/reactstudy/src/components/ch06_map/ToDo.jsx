import { useState } from 'react';

function ToDo() {
  const [todo, setToDo] = useState('');
  const [todoList, setToDoList] = useState([]);

  const handleAdd = () => {
    if (todo.trim()) {
      setToDoList([...todoList, todo]);
      setToDo('');
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>Todo List</h1>
      <input value={todo} onChange={(e) => setToDo(e.target.value)} placeholder="할 일을 입력하세요" />
      <button onClick={handleAdd}>추가</button>
      <ul>
        {todoList.map((t, i) => (
          <li key={i}>{t}</li>
        ))}
      </ul>
    </div>
  );
}

export default ToDo;
