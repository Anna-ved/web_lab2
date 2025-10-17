<%@ page import="by.rozze.web2.model.Point" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="ru">
<head>
  <meta charset="utf-8" />
  <meta name="author" content="Ведерникова Анна" />
  <meta name="description" content="Лабораторная работа №2" />
  <meta
          name="keywords"
          content="попадание точки в заданную область, лабораторная работа по веб-программированию"
  />

  <title>Лабораторная работа №2 по веб-программированию</title>
  <link rel="stylesheet" href="style/main.css" />
  <script>
    function drawDotPosition(x, y, r) {
      const dot = document.getElementById('dot');
      if (!dot) return;

      const svgX = 150 + (x / r) * 100;
      const svgY = 150 - (y / r) * 100;

      dot.setAttribute('cx', svgX.toString());
      dot.setAttribute('cy', svgY.toString());
      dot.style.display = 'block';
      dot.setAttribute('fill', 'red');
    }

    document.addEventListener('DOMContentLoaded', function () {
      <%
      Point lastPoint = (Point) session.getAttribute("lastPoint");
      if (lastPoint != null) {
      %>
      drawDotPosition(<%= lastPoint.getX() %>, <%= lastPoint.getY() %>, <%= lastPoint.getR() %>);
      <%
      }
      %>
      document.querySelector('form').reset();
    });
  </script>

</head>
<body>
<header id="site-header">
  <h2>Автор: Ведерникова Анна Васильевна</h2>
  <h2>Группа: P3209</h2>
  <h2>Вариант: 5432</h2>
</header>
<main id="main-content">
  <form action="controller" method="GET">
    <div class="users-choice">
      <label>Выберите X</label>
      <div class="choice-x">
        <label class="custom-radio">
          <input type="radio" name="x" value="-5" />
          <div class="radio">
            <span>-5</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="-4" />
          <div class="radio">
            <span>-4</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="-3" />
          <div class="radio">
            <span>-3</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="-2" />
          <div class="radio">
            <span>-2</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="-1" />
          <div class="radio">
            <span>-1</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="0" />
          <div class="radio">
            <span>0</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="1" />
          <div class="radio">
            <span>1</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="2" />
          <div class="radio">
            <span>2</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="x" value="3" />
          <div class="radio">
            <span>3</span>
          </div>
        </label>
        <br /><br />
      </div>

      <div class="choice-y">
        <label>Введите Y</label>
        <label>
          <input
                  type="text"
                  placeholder="Введите значение от -3 до 3"
                  name="y"
          />
        </label>
        <span id="errorMessage" style="color: red"></span>
      </div>

      <label>Выберите R</label>
      <div class="choice-r">
        <label class="custom-radio">
          <input type="radio" name="r" value="1" />
          <div class="radio">
            <span>1</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="r" value="1.5" />
          <div class="radio">
            <span>1.5</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="r" value="2" />
          <div class="radio">
            <span>2</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="r" value="2.5" />
          <div class="radio">
            <span>2.5</span>
          </div>
        </label>
        <label class="custom-radio">
          <input type="radio" name="r" value="3" />
          <div class="radio">
            <span>3</span>
          </div>
        </label>
      </div>
      <div class="helper">
        <input type="submit" value="Отправить" class="btn" />
        <input type="reset" name="" value="Очистить" /><br /><br />
      </div>
    </div>
  </form>
  <form>
    <div class="graph">
      <p>Координатная плоскость:</p>
      <svg id="area-graph" width="300px" height="350px" style="cursor: pointer">
        <!-- Оси -->
        <line x1="0" x2="300" y1="150" y2="150"></line>
        <line x1="150" x2="150" y1="0" y2="300"></line>
        <text x="285" y="135">X</text>
        <text x="160" y="15">Y</text>
        <polygon points="150,0 145,15 155,15"></polygon>
        <polygon points="300,150 285,145 285,155"></polygon>
        <!-- Фигуры -->
        <polygon
                points="150,150 250,150 250,250 150,250"
                fill="#6f8ab7"
        ></polygon>
        <path
                d="M 150 150 L 100 150 C 100 120 120 100 150 100 Z"
                fill="#6f8ab7"
        ></path>
        <polygon points="150,150 50,150 150,250" fill="#6f8ab7"></polygon>
        <!-- Палочки -->
        <line x1="50" x2="50" y1="143" y2="157"></line>
        <line x1="100" x2="100" y1="143" y2="157"></line>
        <line x1="200" x2="200" y1="143" y2="157"></line>
        <line x1="250" x2="250" y1="143" y2="157"></line>
        <line x1="143" x2="157" y1="50" y2="50"></line>
        <line x1="143" x2="157" y1="100" y2="100"></line>
        <line x1="143" x2="157" y1="200" y2="200"></line>
        <line x1="143" x2="157" y1="250" y2="250"></line>
        <!-- Значения R на оси X -->
        <text x="40" y="138">-R</text>
        <text x="85" y="138">-R/2</text>
        <text x="190" y="138">R/2</text>
        <text x="245" y="138">R</text>
        <!-- Значения R на оси Y -->
        <text x="162" y="54">R</text>
        <text x="162" y="104">R/2</text>
        <text x="162" y="204">-R/2</text>
        <text x="162" y="254">-R</text>
        <!-- Точка -->
        <circle
                id="dot"
                cx="150"
                cy="150"
                r="5"
                fill="#red"
                style="display: none"></circle>
      </svg>
    </div>
  </form>
  <div id="error-message" style="display: none; color: red;"></div>
  <script>
    function showError(message) {
      const errorDiv = document.getElementById('error-message');
      if (errorDiv) {
        errorDiv.innerHTML = message;
        errorDiv.style.display = 'block';

        setTimeout(() => {
          errorDiv.style.display = 'none';
        }, 5000);
      }
    }
  </script>
  <script src="index.js"></script>
</main>
</body>
<footer>
<a href="documentation.html" target="_blank">Документация</a>
</footer>
</html>
