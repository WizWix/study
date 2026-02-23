// noinspection JSUnusedGlobalSymbols
/**
 * Handles form submission via Fetch API after preventing the default browser submission.
 * @param {SubmitEvent} e 'submit' form event
 * @param {(content: string) => void} onSuccess Callback function for successful fetch
 * @param {(err: Error) => void} onError Callback function for failed fetch
 */
function handleFormSubmit(e, onSuccess, onError) {
  e.preventDefault();
  const form = e.target;
  const url = form.action;
  const formData = new FormData(form);
  // noinspection JSCheckFunctionSignatures
  const bodyData = new URLSearchParams(formData);

  fetch(url, {
    method: 'POST',
    body: bodyData
  })
    .then(async res => {
      if (!res.ok) throw new Error(await res.text())
      return res.text()
    })
    .then(content => onSuccess(content))
    .catch(err => onError(err))
}

/*
document.getElementById('form').addEventListener('submit', e => handleFormSubmit(e, onSuccess, onError));
*/
