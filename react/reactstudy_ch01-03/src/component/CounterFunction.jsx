import { useState, useEffect } from 'react';

function CounterFunction() {
  const [count, setCount] = useState(0);

  useEffect(() => {
    console.log(`현재 count는 ${count}입니다.`);
  }, [count]);

  return (
    <div>
      <p>Count: {count}</p>
      <button onClick={() => setCount(count + 1)}>증가</button>
    </div>
  );
}

export default CounterFunction;
