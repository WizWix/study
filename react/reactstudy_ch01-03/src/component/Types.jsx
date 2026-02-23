function Types() {
  var msg = 'Hello (var)'
  if (true) {
    var msg = 'Changed inside block (var)'
  }

  let count = 1;
  if (true) {
    let count = 2;
    console.log('count: ', count)
  }

  const PI = 3.14

  return (
    <>
      <h1>var, let, const 비교</h1>
      <p>var: {msg}</p>
      <p>let: {count}</p>
      <p>const: {PI}</p>
    </>
  );
}

export default Types;
