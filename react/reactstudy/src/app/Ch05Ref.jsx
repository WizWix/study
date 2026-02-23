import { useRef } from 'react';
import ScrollBox from '../components/ch05_ref/ScrollBox';

function Ch05Ref() {
  const sb = useRef();
  return (
    <div>
      <ScrollBox ref={sb} />
      <button onClick={() => sb.current.scrollToBottom()}>맨 밑으로</button>
    </div>
  );
}

export default Ch05Ref;
