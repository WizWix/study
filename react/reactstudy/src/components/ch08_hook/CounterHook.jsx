import { useReducer, useState } from 'react';

function reducer(state, action) {
  switch (action.type) {
    case 'increment':
      return { value: state.value + 1 };
    case 'decrement':
      return { value: state.value - 1 };
    default:
      return state;
  }
}

export function CounterHook1() {
  const [count, setCount] = useState(0);
  return (
    <>
      <p>현재 값: {count}</p>
      <button onClick={() => setCount(count + 1)}>증가</button>
      <button onClick={() => setCount(count - 1)}>감소</button>
    </>
  );
}

export function CounterHook2() {
  const [state, dispatch] = useReducer(reducer, { value: 0 });

  return (
    <>
      <p>현재 값: {state.value}</p>
      <button onClick={() => dispatch({ type: 'increment' })}>증가</button>
      <button onClick={() => dispatch({ type: 'decrement' })}>감소</button>
    </>
  );
}
