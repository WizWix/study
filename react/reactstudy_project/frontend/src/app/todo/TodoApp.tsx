import cn from 'classnames';
import { ChangeEvent, FormEvent, ReactNode, useCallback, useRef, useState } from 'react';
import { MdAdd, MdCheckBox, MdCheckBoxOutlineBlank, MdRemoveCircleOutline } from 'react-icons/md';
import './TodoApp.scss';

interface Todo {
  id: number;
  text: string;
  checked: boolean;
}

export function TodoApp() {
  const [todos, setTodos] = useState<Todo[]>([
    { id: 1, text: '리액트의 기초 알아보기', checked: true },
    { id: 2, text: '컴포넌트 스타일링 해보기', checked: true },
    { id: 3, text: '일정 관리 앱 만들어 보기', checked: false },
  ]);
  const nextId = useRef<number>(4);

  const onInsert = useCallback((text: string) => {
    if (!text.trim()) return;
    const todo: Todo = {
      id: nextId.current,
      text: text,
      checked: false,
    };
    setTodos((prevTodos) => prevTodos.concat(todo));
    nextId.current += 1;
  }, []);

  const onRemove = useCallback((id: number) => setTodos((prevTodos) => prevTodos.filter((t) => t.id !== id)), []);

  const onToggle = useCallback((id: number) => setTodos((prevTodos) => prevTodos.map((t) => (t.id === id ? { ...t, checked: !t.checked } : t))), []);

  return (
    <TodoTemplate>
      <TodoInsert onInsert={onInsert} />
      <TodoList todos={todos} onRemove={onRemove} onToggle={onToggle} />
    </TodoTemplate>
  );
}

interface TodoTemplateProps {
  children: ReactNode;
}

function TodoTemplate({ children }: TodoTemplateProps) {
  return (
    <div className="TodoTemplate">
      <div className="app-title">일정 관리</div>
      <div className="content">{children}</div>
    </div>
  );
}

interface TodoInsertProps {
  onInsert: (text: string) => void;
}

function TodoInsert({ onInsert }: TodoInsertProps) {
  const [value, setValue] = useState('');

  const onChange = useCallback((e: ChangeEvent<HTMLInputElement>) => setValue(e.target.value), []);
  const onSubmit = useCallback(
    (e: FormEvent) => {
      onInsert(value);
      setValue('');
      e.preventDefault();
    },
    [onInsert, value],
  );

  return (
    <form className="TodoInsert" onSubmit={onSubmit}>
      <input placeholder="할 일을 입력하세요" value={value} onChange={onChange} />
      <button type="submit">
        <MdAdd />
      </button>
    </form>
  );
}

interface TodoListItemProps {
  todo: Todo;
  onRemove: (id: number) => void;
  onToggle: (id: number) => void;
}

function TodoListItem({ todo, onRemove, onToggle }: TodoListItemProps) {
  const { id, text, checked } = todo;
  return (
    <div className="TodoListItem">
      <div className={cn('checkbox', { checked })} onClick={() => onToggle(id)}>
        {checked ? <MdCheckBox /> : <MdCheckBoxOutlineBlank />}
        <div className="text">{text}</div>
      </div>
      <div className="remove" onClick={() => onRemove(id)}>
        <MdRemoveCircleOutline />
      </div>
    </div>
  );
}

interface TodoListProps {
  todos: Todo[];
  onRemove: (id: number) => void;
  onToggle: (id: number) => void;
}

function TodoList({ todos, onRemove, onToggle }: TodoListProps) {
  return (
    <div className="TodoList">
      {todos.map((todo) => (
        <TodoListItem todo={todo} key={todo.id} onRemove={onRemove} onToggle={onToggle} />
      ))}
    </div>
  );
}
