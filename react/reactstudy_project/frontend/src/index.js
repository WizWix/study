import React from 'react';
import ReactDOM from 'react-dom/client';
import './normalize.css';
import './index.css';
// import { TodoApp } from './app/todo/TodoApp.tsx';
import { BlogApp } from './app/blog/Blog';
// import { Nautuer } from './app/nautuer/components/RouteApp';
// import { BlogApp2 } from './app/blog2/BlogApp';

const root = ReactDOM.createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <BlogApp />
  </React.StrictMode>,
);
