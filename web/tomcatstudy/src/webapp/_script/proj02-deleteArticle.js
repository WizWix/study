function doDelete(id) {
  fetch('delete.do?id=' + id, {method: 'DELETE'})
      .then(res => res.json())
      .then(data => {
        alert(data.message);
        if (data.success) window.location.href = './'
      })
      .catch(err => alert(err));
}
