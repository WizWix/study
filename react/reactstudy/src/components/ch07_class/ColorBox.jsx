import { useEffect } from 'react';
import $ from 'jquery';

function ColorBox() {
  useEffect(() => {
    // Mount
    $('#colorBtn').on('click', () => {
      $('#box').toggleClass('highlight');
    });

    // Cleanup
    return () => {
      $('#colorBtn').off('click');
    };
  }, []);

  return (
    <div style={{ padding: 30, fontFamily: 'Arial' }}>
      <h1>React + jQuery 실습</h1>
      <div id="box" style={{ width: 100, height: 100, margin: 10, display: 'flex', justifyContent: 'center', alignItems: 'center' }}>색상 박스</div>
      <button id="colorBtn">배경색 토글 (jQuery)</button>
      <style>{`
        .highlight {
          background-color: #ffd54f !important;
          color: #000;
        }
      `}</style>
    </div>
  );
}

export default ColorBox;
