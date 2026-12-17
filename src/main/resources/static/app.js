// В поиск попадают только данные, без текста кнопок.
const search = document.querySelector('#search');
if (search) {
    const rows = document.querySelectorAll('tbody tr');
    function filterRows() {
        const query = search.value.trim().toLowerCase();
        let found = 0;
        for (const row of rows) {
            const cells = Array.from(row.cells).slice(0, -1);
            const match = query.startsWith('#')
                ? cells[0].textContent === query.slice(1)
                : cells.some(cell => cell.textContent.toLowerCase().includes(query));
            row.hidden = !match;
            if (match) found++;
        }
        document.querySelector('#found').textContent = found;
        document.querySelector('#empty').hidden = found > 0;
    }
    // Сохраняем текущий поиск при переходе между вариантами сортировки.
    search.value = new URLSearchParams(location.search).get('q') || '';
    for (const link of document.querySelectorAll('.switch a')) {
        link.addEventListener('click', () => {
            const url = new URL(link.href);
            if (search.value) url.searchParams.set('q', search.value);
            link.href = url.href;
        });
    }
    search.addEventListener('input', filterRows);
    window.addEventListener('pageshow', filterRows);
}

for (const form of document.querySelectorAll('.remove')) {
    form.addEventListener('submit', event => {
        const row = form.closest('tr');
        const text = 'Удалить запись № ' + row.cells[0].textContent + ' «' + row.cells[1].textContent + '»?';
        if (!confirm(text)) event.preventDefault();
    });
}
