import CounterClass2 from '../component/CounterClass2';
import MyComponent from '../component/MyComponent';

function App5() {
  return (
    <>
      <CounterClass2 />
      <MyComponent name="리액트" favoriteNumber="3">
        자식
      </MyComponent>
    </>
  );
}

export default App5;
