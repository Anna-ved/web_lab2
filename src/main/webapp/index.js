function validatePoint(x, y, r) {
    const errors = [];
    if (isNaN(x) || x < -5 || x > 3) {
        errors.push('X должен быть числом от -5 до 3');
    }
    if (isNaN(y) || y < -3 || y > 3) {
        errors.push('Y должен быть числом от -3 до 3');
    }
    const validR = [1, 1.5, 2, 2.5, 3];
    if (isNaN(r) || !validR.includes(parseFloat(r))) {
        errors.push('R должен быть одним из: 1, 1.5, 2, 2.5, 3');
    }

    return errors;
}
function handleFormSubmit() {
    event.preventDefault();

    const xElement = document.querySelector('input[name="x"]:checked');
    const x = xElement ? xElement.value : null;
    const y = document.querySelector('input[name="y"]')?.value;
    const r = getSelectedR();

    if (!x || !y || !r) {
        showError('Все поля должны быть заполнены!');
        return;
    }

    const numX = parseFloat(x);
    const numY = parseFloat(y);
    const numR = parseFloat(r);

    let errors = validatePoint(numX, numY, numR)

    if (errors.length > 0) {
        showError(errors.join('<br>'));
        return;
    }
    submitPoint(numX, numY, numR);
}
function handleGraphClick(event) {
    const rValue = getSelectedR();
    if (!rValue) {
        showError('Сначала установите радиус R!');
        return;
    }

    const rect = this.getBoundingClientRect();
    const x = event.clientX - rect.left;
    const y = event.clientY - rect.top;
    const mathX = ((x - 150) / 100) * rValue;
    const mathY = ((150 - y) / 100) * rValue;

    const roundedX = Math.round(mathX * 100) / 100;
    const roundedY = Math.round(mathY * 100) / 100;

    const validXValues = [-5, -4, -3, -2, -1, 0, 1, 2, 3];
    let closestX = validXValues[0];
    let minDistance = Math.abs(roundedX - closestX);

    for (let i = 1; i < validXValues.length; i++) {
        const distance = Math.abs(roundedX - validXValues[i]);
        if (distance < minDistance) {
            minDistance = distance;
            closestX = validXValues[i];
        }
    }

    const maxDistance = 0.5;
    if (minDistance > maxDistance) {
        showError('Невозможно определить координаты точки. Кликните ближе к значениям X: -5, -4, -3, -2, -1, 0, 1, 2, 3');
        return;
    }

    if (roundedY < -3 || roundedY > 3) {
        showError('Невозможно определить координаты точки. Y должен быть от -3 до 3');
        return;
    }

    const xRadio = document.querySelector(`input[name="x"][value="${closestX}"]`);
    if (xRadio) {
        xRadio.checked = true;
    }
    submitPoint(closestX, roundedY, rValue);
}


function submitPoint(x, y, r) {
    clearError();
    const form = document.createElement('form');
    form.method = 'GET';
    form.action = 'controller';

    ['x', 'y', 'r'].forEach(name => {
        const input = document.createElement('input');
        input.type = 'hidden';
        input.name = name;
        input.value = {x, y, r}[name];
        form.appendChild(input);
    });

    document.body.appendChild(form);
    form.submit();
}

function showError(message) {
    const errorDiv = document.getElementById('error-message');
    if (errorDiv) {
        errorDiv.textContent = message;
        errorDiv.style.display = 'block';
        setTimeout(() => {
            errorDiv.style.display = 'none';
        }, 5000);
    }
}

function clearError() {
    const errorDiv = document.getElementById('error-message');
    if (errorDiv) {
        errorDiv.style.display = 'none';
    }
}

function getSelectedR() {
    const rRadio = document.querySelector('input[name="r"]:checked');
    return rRadio ? parseFloat(rRadio.value) : null;
}

document.addEventListener('DOMContentLoaded', function () {
    const graph = document.getElementById('area-graph');
    if (graph) {
        graph.addEventListener('click', handleGraphClick);
    }
    const form = document.querySelector('form');
    if (form) {
        form.addEventListener('submit', handleFormSubmit);
    }

    const urlParams = new URLSearchParams(window.location.search);
    const x = urlParams.get('x');
    const y = urlParams.get('y');
    const r = urlParams.get('r');

    if (x && y && r) {
        drawDotPosition(x, y, r);
    }
});
