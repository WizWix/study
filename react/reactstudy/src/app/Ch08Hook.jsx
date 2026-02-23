// import { CounterHook1 } from '../components/ch08_hook/CounterHook';
import { InfoHook } from '../components/ch08_hook/InfoHook';
import { CounterHook2 } from '../components/ch08_hook/CounterHook';
import { AverageHook } from '../components/ch08_hook/AvgHook';

export function Ch08Hook() {
  return (
    <>
      {/* <CounterHook1 /> */}
      <InfoHook />
      <hr />
      <CounterHook2 />
      <hr />
      <AverageHook />
    </>
  );
}
