import { useCallback, useMemo, useRef, useState } from 'react';

function getAverage(numbers) {
  if (numbers.length === 0) return 0;
  const avg = numbers.reduce((a, b) => a + b) / numbers.length;
  console.log('평균값:', avg);
  return avg;
}

export function AverageHook() {
  const [list, setList] = useState([100, 200, 300]);
  const [number, setNumber] = useState('');
  const inputRef = useRef(null);

  const onChange = useCallback((e) => {
    setNumber(e.target.value);
  }, []);

  const onInsert = useCallback(() => {
    const val = parseInt(number);
    if (isNaN(val)) return;
    setList((prevList) => prevList.concat(val));
    setNumber('');
    inputRef.current.focus();
  }, [number]);

  const onKeyDown = useCallback(
    (e) => {
      if (e.key === 'Enter') onInsert();
    },
    [onInsert],
  );

  const avg = useMemo(() => getAverage(list), [list]);

  return (
    <div>
      <input value={number} onChange={onChange} onKeyDown={onKeyDown} ref={inputRef} />
      <button onClick={onInsert}>추가</button>
      <p>
        <b>평균값:</b>&nbsp;{avg}
      </p>
      <ul>
        {list.map((n, i) => (
          <li key={i}>{n}</li>
        ))}
      </ul>
    </div>
  );
}
