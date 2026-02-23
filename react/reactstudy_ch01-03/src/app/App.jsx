// This is component, so its name must start with Uppercase
// import logo from './logo.svg';

function App({ cond, nullable }) {
  const myStyle = {
    backgroundColor: 'black',
    color: 'aqua',
  };

  return (
    <>
      <h1>🚀 Hello React! ➕➖✖➗</h1>
      <p>1. React</p>
      <p>{cond === '리액트' ? "2. '리액트'입니다" : "2. '리액트'가 아닙니다"}</p>
      {cond === '리액트!' && <p>3. 리액트!입니다</p>}
      <p>4. {nullable || 'undefined'}</p>
      <p style={{ backgroundColor: '#999', color: 'aqua', fontSize: '2rem' }}>5. 스타일 적용</p>
      <p style={myStyle}>6. 스타일 적용</p>
      <input />
      <hr />
    </>
  );
}

export default App;
