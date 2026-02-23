import { useState } from 'react';

function SumAll() {
  const [input, setInput] = useState('');
  const [numbers, setNumbers] = useState([]);
  const [sum, setSum] = useState(0);

  const handleAdd = () => {
    const number = parseFloat(input);
    if (!isNaN(number)) {
      setNumbers([...numbers, number]);
      setInput('');
    }
  };

  const calculateSum = () => {
    let total = 0;
    numbers.forEach(n => total += n);
    setSum(total);
  }

  return (
    <div>
      <h1>숫자 합계 계산기</h1>
      <input value={input} onChange={(e) => setInput(e.target.value)} placeholder='숫자 입력' type='number' />
      <button onClick={handleAdd}>추가</button>
      <button onClick={calculateSum}>총합 계산</button>
      <h3>입력된 숫자 목록</h3>
      <ul>
        {numbers.map((n, idx) => (<li key={idx}>{n}</li>))}
      </ul>
      <h3>총합: {sum}</h3>
    </div>
  );
}

export default SumAll;
