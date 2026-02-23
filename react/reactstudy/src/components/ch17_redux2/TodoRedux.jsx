import React from 'react';
import { createAction } from 'redux-actions';

const TodoItem = React.memo(({ todo, onToggle, onRemove }) => {
  const handleToggle = () => onToggle(todo.id);
  const handleRemove = () => onRemove(todo.id);
  return (
    <div>
      <input type="checkbox" onClick={handleToggle} checked={todo.done} readOnly={true} />
      <span style={{ textDecoration: todo.done ? 'line-through' : 'none' }}>{todo.text}</span>
      <button onClick={handleRemove}>삭제</button>
    </div>
  );
});

export const TodoRedux = ({ input, todos, onChangeInput, onInsert, onToggle, onRemove }) => {
  const onSubmit = (e) => {
    e.preventDefault();
    if (!input.trim()) return;
    onInsert(input);
    onChangeInput('');
  };

  const onChange = (e) => onChangeInput(e.target.value);

  return (
    <div>
      <form onSubmit={onSubmit}>
        <input value={input} onChange={onChange} />
        <button type="submit">등록</button>
      </form>
      <div>
        {todos.map((todo) => (
          <TodoItem key={todo.id} todo={todo} onToggle={onToggle} onRemove={onRemove}></TodoItem>
        ))}
      </div>
    </div>
  );
};

// -----------------------------------------------------------------------------

let id = 3;

const initialState = {
  input: '',
  todos: [
    { id: 1, text: '할 일 1', done: true },
    { id: 2, text: '할 일 2', done: false },
  ],
};

const CHANGE_INPUT = 'todo/CHANGE_INPUT';
const INSERT = 'todo/INSERT';
const TOGGLE = 'todo/TOGGLE';
const REMOVE = 'todo/REMOVE';

export const changeInput = createAction(CHANGE_INPUT, (input) => input);

export const insert = createAction(INSERT, (text) => ({
  id: id++,
  text,
  done: false,
}));
export const toggle = createAction(TOGGLE, (id) => id);
export const remove = createAction(REMOVE, (id) => id);

export function todo(state = initialState, action) {
  switch (action.type) {
    case CHANGE_INPUT:
      return { ...state, input: action.payload };
    case INSERT:
      return { ...state, todos: state.todos.concat(action.payload) };
    case TOGGLE:
      return { ...state, todos: state.todos.map((t) => (t.id === action.payload ? { ...t, done: !t.done } : t)) };
    case REMOVE:
      return { ...state, todos: state.todos.filter((t) => t.id !== action.payload) };
    default:
      return state;
  }
}
