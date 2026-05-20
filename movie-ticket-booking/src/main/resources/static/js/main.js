function createMovieCard(movie) {
    const statusClass = {
        'NOW_SHOWING': 'badge-now-showing',
        'COMING_SOON': 'badge-coming-soon',
        'TRENDING': 'badge-trending'
    }[movie.status] || 'bg-secondary';

    const statusLabel = (movie.status || '').replace('_', ' ');

    return `
        <div class="col-6 col-sm-4 col-md-3 col-lg-2">
            <div class="movie-card h-100" onclick="window.location.href='/pages/movie-detail.html?id=${movie.id}'" style="cursor:pointer">
                <img src="${movie.posterUrl || 'https://via.placeholder.com/300x450/1a1a1a/dc3545?text=No+Poster'}"
                     alt="${movie.title}" loading="lazy"
                     onerror="this.src='https://via.placeholder.com/300x450/1a1a1a/dc3545?text=No+Poster'">
                <div class="movie-card-body">
                    <div class="movie-card-title">${movie.title}</div>
                    <div class="d-flex justify-content-between align-items-center mt-1">
                        <span class="movie-card-info">${movie.genre || 'N/A'}</span>
                        ${movie.rating ? `<span class="rating-badge"><i class="bi bi-star-fill"></i> ${movie.rating}</span>` : ''}
                    </div>
                    <div class="mt-2">
                        <span class="badge ${statusClass}" style="font-size:0.7rem">${statusLabel}</span>
                    </div>
                </div>
            </div>
        </div>
    `;
}

async function loadTrendingMovies() {
    const container = document.getElementById('trendingMovies');
    if (!container) return;

    try {
        const res = await fetch('/api/movies/trending');
        const movies = await res.json();
        container.innerHTML = movies.length
            ? movies.map(createMovieCard).join('')
            : '<div class="col-12 text-center text-muted">No trending movies found</div>';
    } catch (err) {
        container.innerHTML = '<div class="col-12 text-center text-danger">Failed to load movies</div>';
    }
}

async function loadNowShowingMovies() {
    const container = document.getElementById('nowShowingMovies');
    if (!container) return;

    try {
        const res = await fetch('/api/movies?status=NOW_SHOWING&size=8');
        const data = await res.json();
        const movies = data.content || [];
        container.innerHTML = movies.length
            ? movies.map(createMovieCard).join('')
            : '<div class="col-12 text-center text-muted">No movies available</div>';
    } catch (err) {
        container.innerHTML = '<div class="col-12 text-center text-danger">Failed to load movies</div>';
    }
}

function searchMovies() {
    const query = document.getElementById('searchInput').value.trim();
    if (query) {
        window.location.href = `/pages/movies.html?search=${encodeURIComponent(query)}`;
    }
}

document.addEventListener('keypress', (e) => {
    if (e.key === 'Enter' && document.getElementById('searchInput')) {
        searchMovies();
    }
});
