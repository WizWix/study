import { BrowserRouter } from "react-router-dom";
// import { BootstrapApp } from '../components/ch18_bootstrap/BootstrapApp';
// import { AjaxAppFetch } from "../components/ch18_bootstrap/AjaxApp";
// import { AjaxAppAxios } from "../components/ch18_bootstrap/AjaxApp";
// import { AjaxApp2Fetch } from "../components/ch18_bootstrap/AjaxApp2";
import { RouterDemo } from "../components/ch18_bootstrap/RouterDemo";

export default function Ch18Bootstrap() {
  // return <BootstrapApp />;
  // return <AjaxAppAxios />
  // return <AjaxApp2Fetch />
  return (
    <BrowserRouter>
      <RouterDemo />
    </BrowserRouter>
  )
}
