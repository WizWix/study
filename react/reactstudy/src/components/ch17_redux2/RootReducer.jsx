import { combineReducers } from 'redux';
import { counter } from './CounterRedux';
import { todo } from './TodoRedux';

export const rootReducer = combineReducers({ counter, todo });
