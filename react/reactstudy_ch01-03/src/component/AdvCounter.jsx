import { useMemo, useState } from 'react';

function AdvCounter() {
  const [count, setCount] = useState(0);
  const [history, setHistory] = useState([]);

  const handleChange = (d) => {
    const newCount = count + d;
    setCount(newCount);
    setHistory(prev => [...prev, `${d > 0 ? '+' : ''}${d} -> ${newCount}`]);
  };

  const handleReset = () => {
    setCount(0);
    setHistory([]);
  };

  const max = useMemo(() => Math.max(...history.map(h => parseInt(h.split('->')[1])) || [0]), [history]);
  const min = useMemo(() => Math.min(...history.map(h => parseInt(h.split('->')[1])) || [0]), [history]);

  return (
    <div>
      <h1>고급 카운터</h1>
      <p>현재 숫자: <b>{count}</b></p>
      <button onClick={() => handleChange(1)}>+1</button>
      <button onClick={() => handleChange(-1)}>-1</button>
      <button onClick={handleReset}>초기화</button>
      <p>최대값: {max}, 최소값: {min}</p>
      <h3>이력</h3>
      <ul>
        {history.map((h, idx) => (<li key={idx}>{h}</li>))}
      </ul>
    </div>
  );
}

export default AdvCounter;
