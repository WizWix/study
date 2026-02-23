import { Link } from 'react-router-dom';

export function ReactRouter1() {
  return (
    <>
      <h1>path='/'</h1>
      <h3>React Router</h3>
      <Link to="/reactRouter2">reactRouter2</Link>
      <Link to="/login">Login</Link>
    </>
  );
}
