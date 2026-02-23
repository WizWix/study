import { useEffect, useState } from 'react';

function TimerFunction() {
  const [seconds, setSeconds] = useState(0);

  useEffect(() => {
    console.log('🧠 타이머 시작됨');
    const interval = setInterval(() => setSeconds((s) => s + 1), 1000);
    return () => {
      clearInterval(interval);
      console.log('🛑 타이머 종료됨');
    };
  }, []);

  useEffect(() => {
    console.log(`🔄 seconds 업데이트: ${seconds}`);
  }, [seconds]);

  return <div>{seconds} 초</div>;
}

export default TimerFunction;
