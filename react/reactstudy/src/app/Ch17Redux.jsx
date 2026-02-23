import { legacy_createStore as createStore } from '@reduxjs/toolkit';
import { Provider, useDispatch, useSelector } from 'react-redux';
import { CounterRedux, decrease, increase } from '../components/ch17_redux2/CounterRedux';
import { rootReducer } from '../components/ch17_redux2/RootReducer';
import { changeInput, insert, remove, TodoRedux, toggle } from '../components/ch17_redux2/TodoRedux';
//
import { configureStore } from '@reduxjs/toolkit';
import { counterSlice, ReduxDemo1 } from '../components/ch17_redux2/ReduxDemo1';

export function Ch17Redux1() {
  const { number } = useSelector((state) => state.counter);
  const { input, todos } = useSelector((state) => state.todo);
  const dispatch = useDispatch();
  const store = createStore(rootReducer);

  return (
    <Provider store={store}>
      <div style={{ margin: 10 }}>
        <CounterRedux number={number} onIncrease={() => dispatch(increase())} onDecrease={() => dispatch(decrease())} />
        <hr />
        <TodoRedux input={input} todos={todos} onChangeInput={(val) => dispatch(changeInput(val))} onInsert={(val) => dispatch(insert(val))} onToggle={(id) => dispatch(toggle(id))} onRemove={(id) => dispatch(remove(id))} />
      </div>
    </Provider>
  );
}

export function Ch17Redux2() {
  const store = configureStore({ reducer: { counter: counterSlice.reducer } });
  return (
    <Provider store={store}>
      <ReduxDemo1 />
    </Provider>
  );
}
