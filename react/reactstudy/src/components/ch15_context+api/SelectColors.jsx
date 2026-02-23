import { createContext, useContext, useMemo, useState } from 'react';

const colors = ['red', 'orange', 'yellow', 'green', 'blue', 'purple', 'violet'];

export function SelectColorsApp() {
  return (
    <ColorProvider>
      <div>
        <SelectColors />
        <hr />
        <ColorBox />
      </div>
    </ColorProvider>
  );
}

function ColorProvider({ children }) {
  const [color, setColor] = useState('black');
  const [subcolor, setSubColor] = useState('red');
  const value = useMemo(
    () => ({
      state: { color, subcolor },
      actions: { setColor, setSubColor },
    }),
    [color, subcolor],
  );
  return <ColorContext.Provider value={value}>{children}</ColorContext.Provider>;
}

const ColorContext = createContext({
  state: { color: 'black', subcolor: 'red' },
  actions: {
    setColor: () => {},
    setSubColor: () => {},
  },
});

function ColorBox() {
  const { state } = useContext(ColorContext);

  return (
    <div style={{ display: 'flex' }}>
      <div style={{ background: state.color, width: '6rem', height: '6rem' }} />
      <div style={{ background: state.subcolor, width: '6rem', height: '6rem' }} />
    </div>
  );
}

function SelectColors() {
  const { actions } = useContext(ColorContext);

  return (
    <div>
      <h2>색상 선택</h2>
      <div style={{ display: 'flex' }}>
        {colors.map((color) => (
          <div
            key={color}
            style={{ background: color, width: '3rem', height: '3rem', cursor: 'pointer' }}
            onClick={() => actions.setColor(color)}
            onContextMenu={(e) => {
              e.preventDefault();
              actions.setSubColor(color);
            }}
          />
        ))}
      </div>
    </div>
  );
}
