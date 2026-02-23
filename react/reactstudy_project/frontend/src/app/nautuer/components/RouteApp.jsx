import { BrowserRouter, Route, Routes } from 'react-router-dom';
import '../css/new.css';
import { Footer } from './footer/Footer';
import { HeaderAdmin } from './header/HeaderAdmin';
import { LoginForm } from './LoginForm';
import { ReactRouter1 } from './ReactRouter1';
import { ReactRouter2 } from './ReactRouter2';

export function Nautuer() {
  return (
    <BrowserRouter>
      <div className="App">
        <HeaderAdmin />
        <main>
          <Routes>
            <Route path="/" element={<ReactRouter1 />} />
            <Route path="/login" element={<LoginForm />} />
            <Route path="/reactRouter2" element={<ReactRouter2 />} />
          </Routes>
        </main>
        <Footer name="AAA" />
      </div>
    </BrowserRouter>
  );
}
