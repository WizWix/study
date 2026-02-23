import logimg from '../img/main/log_img.png';
import logi2 from '../img/main/m_log_i2.png';
import logi3 from '../img/main/m_log_i3.png';

export function LoginForm() {
  const handleSubmit = () => {};

  return (
    <section className="main">
      <div className="m_login">
        <h3>
          <span>
            <img src={logimg} alt="" />
          </span>
          LOGIN
        </h3>
        <div className="log_box">
          <form onSubmit={handleSubmit}>
            <div className="in_ty1">
              <span>
                <img src={logi3} alt="" />
              </span>
              <input type="text" placeholder="이메일" />
            </div>
            <div className="in_ty1">
              <span className="ic_2">
                <img src={logi2} alt="" />
              </span>
              <input type="password" placeholder="비밀번호" />
            </div>
            <ul className="af"></ul>
            <button className="s_bt" type="submit">
              로그인
            </button>
          </form>
        </div>
      </div>
    </section>
  );
}
