/** @type {React.CSSProperties} */
const style = {};

function HeaderBlock({ children }) {
  return <div style={style}>{children}</div>;
}

export function Header({ children }) {
  return <HeaderBlock>{children}</HeaderBlock>;
}
