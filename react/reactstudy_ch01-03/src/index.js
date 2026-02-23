import React from 'react';
import ReactDOM from 'react-dom/client';
import './normalize.css';
import './index.css';
import SumAll from './component/SumAll';

const root = ReactDOM.createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <SumAll />
  </React.StrictMode>,
);
