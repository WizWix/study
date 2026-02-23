import CounterClass from '../component/CounterClass';
import CounterFunction from '../component/CounterFunction';
import TimerClass from '../component/TimerClass';
import TimerFunction from '../component/TimerFunction';

function App2() {
  return (
    <>
      <h1>Class Component</h1>
      <CounterClass />
      <p></p>
      <TimerClass />
      <hr />
      <h1>Function Component</h1>
      <CounterFunction />
      <p></p>
      <TimerFunction />
    </>
  );
}

export default App2;
