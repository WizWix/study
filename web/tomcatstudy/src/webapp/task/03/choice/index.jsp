<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Choice Dog</title>
</head>
<body>
<h1>당신이 좋아하는 강아지를 선택하세요</h1>
<form action="../result" method="post">
  <input type="checkbox" id="poodle" name="dog" value="푸들"><label for="poodle">푸들</label><br>
  <input type="checkbox" id="jindo" name="dog" value="진돗개"><label for="jindo">진돗개</label><br>
  <input type="checkbox" id="pungsan" name="dog" value="풍산개"><label for="pungsan">풍산개</label><br>
  <input type="checkbox" id="sapsaree" name="dog" value="삽살개"><label for="sapsaree">삽살개</label><br>
  <input type="submit" value="선택">
</form>
<form action="../result.jsp" method="post">
  <input type="checkbox" id="poodle2" name="dog" value="푸들"><label for="poodle2">푸들</label><br>
  <input type="checkbox" id="jindo2" name="dog" value="진돗개"><label for="jindo2">진돗개</label><br>
  <input type="checkbox" id="pungsan2" name="dog" value="풍산개"><label for="pungsan2">풍산개</label><br>
  <input type="checkbox" id="sapsaree2" name="dog" value="삽살개"><label for="sapsaree2">삽살개</label><br>
  <input type="submit" value="선택">
</form>
</body>
</html>
