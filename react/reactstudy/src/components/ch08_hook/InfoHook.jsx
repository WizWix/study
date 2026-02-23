import { useEffect, useReducer, useState } from 'react';

function reducer(state, action) {
  switch (action.type) {
    case 'change':
      return {
        ...state,
        [action.name]: action.value,
      };
    case 'reset':
      return action.initialForm;
    default:
      return state;
  }
}

function useInputs(initialForm) {
  const [state, dispatch] = useReducer(reducer, initialForm);

  const onChange = (e) => {
    dispatch({
      type: 'change',
      name: e.target.name,
      value: e.target.value,
    });
  };

  const reset = () => dispatch({ type: 'reset', initialForm });

  return [state, onChange, reset];
}

export function InfoHook() {
  const [form, onChange, reset] = useInputs({
    name: '',
    nickname: '',
  });
  const { name, nickname } = form;
  const [visible, setVisible] = useState(false);

  useEffect(() => {
    console.log('render 완료', { name, nickname });

    return () => {
      console.log('cleanup');
      console.log({ name, nickname });
    };
  }, [name, nickname]);

  return (
    <>
      <button onClick={() => setVisible(!visible)}>{visible ? '숨기기' : '보이기'}</button>
      <div style={{ display: visible ? 'block' : 'none' }}>
        <input name="name" value={name} onChange={onChange} />
        <input name="nickname" value={nickname} onChange={onChange} />
        <button onClick={reset}>초기화</button>
        <p>
          <b>이름:</b>&nbsp;{name}
          <br />
          <b>닉네임:</b>&nbsp;{nickname}
        </p>
      </div>
    </>
  );
}
