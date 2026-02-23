import { legacy_createStore as createStore } from 'redux';

const divToggle = document.querySelector('.toggle');
const counter = document.querySelector('h1#counter');
const btnIncrease = document.querySelector('button#increase');
const btnDecrease = document.querySelector('button#decrease');

const TOGGLE_SWITCH = 'TOGGLE_SWITCH';
const INCREASE = 'INCREASE';
const DECREASE = 'DECREASE';

const initialState = {
  counter: 0,
  toggle: false,
};

const toggleSwitch = () => ({ type: TOGGLE_SWITCH });
const increase = (difference) => ({ type: INCREASE, difference });
const decrease = (difference) => ({ type: DECREASE, difference });

function reducer(state = initialState, action) {
  switch (action.type) {
    case TOGGLE_SWITCH:
      return {
        ...state,
        toggle: !state.toggle,
      };
    case INCREASE:
      return {
        ...state,
        counter: state.counter + action.difference,
      };
    case DECREASE:
      return {
        ...state,
        counter: state.counter - action.difference,
      };
    default:
      return state;
  }
}

const store = createStore(reducer);

function render() {
  const state = store.getState();

  if (state.toggle) divToggle.classList.add('active');
  else divToggle.classList.remove('active');

  counter.innerText = state.counter;
}

render();
store.subscribe(render);

function listener() {}
const unsubscribe = store.subscribe(listener);
unsubscribe();

divToggle.onclick = () => store.dispatch(toggleSwitch());
btnIncrease.onclick = () => store.dispatch(increase(1));
btnDecrease.onclick = () => store.dispatch(decrease(1));
