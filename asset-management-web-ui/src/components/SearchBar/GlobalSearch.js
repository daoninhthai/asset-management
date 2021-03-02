import './GlobalSearch.css';

import React, { useState, useEffect, useRef, useCallback } from 'react';

const GlobalSearch = ({
    placeholder = 'Search...',
    onSearch,
    suggestions = [],
}) => {
    const [query, setQuery] = useState('');
    const [showSuggestions, setShowSuggestions] = useState(false);
    const [filteredSuggestions, setFilteredSuggestions] = useState([]);
    const inputRef = useRef(null);
    const containerRef = useRef(null);
    const debounceTimer = useRef(null);

    const debouncedSearch = useCallback(
        (value) => {
            clearTimeout(debounceTimer.current);
            debounceTimer.current = setTimeout(() => {
                if (onSearch) {
                    onSearch(value);
                }
            }, 300);
        },
        [onSearch]
    );

    useEffect(() => {
        return () => clearTimeout(debounceTimer.current);
    }, []);

    useEffect(() => {
        const handleClickOutside = (e) => {
            if (containerRef.current && !containerRef.current.contains(e.target)) {
                setShowSuggestions(false);
            }
        };
        document.addEventListener('mousedown', handleClickOutside);
        return () => document.removeEventListener('mousedown', handleClickOutside);
    }, []);

    const handleChange = (e) => {
        const value = e.target.value;
        setQuery(value);
        debouncedSearch(value);

        if (value.trim() && suggestions.length > 0) {
            const filtered = suggestions.filter((s) =>
                s.toLowerCase().includes(value.toLowerCase())
            );
            setFilteredSuggestions(filtered);
            setShowSuggestions(filtered.length > 0);
        } else {
            setShowSuggestions(false);
        }
    };

    const handleSuggestionClick = (suggestion) => {
        setQuery(suggestion);
        setShowSuggestions(false);
        if (onSearch) {
            onSearch(suggestion);
        }
    };

    const handleClear = () => {
        setQuery('');
        setShowSuggestions(false);
        if (onSearch) {
            onSearch('');
        }
        inputRef.current.focus();
    };

    return (
        <div className="global-search" ref={containerRef}>
            <span className="search-icon">&#128269;</span>
            <input
                ref={inputRef}
                type="text"
                className="search-input"
                placeholder={placeholder}
                value={query}
                onChange={handleChange}
                onFocus={() => {
                    if (filteredSuggestions.length > 0 && query.trim()) {
                        setShowSuggestions(true);
                    }
                }}
            />
            {query && (
                <button className="search-clear-btn" onClick={handleClear} aria-label="Clear search">
                    &times;
                </button>
            )}
            {showSuggestions && (
                <ul className="search-suggestions">
                    {filteredSuggestions.map((item, idx) => (
                        <li
                            key={idx}
                            className="search-suggestion-item"
                            onClick={() => handleSuggestionClick(item)}
                        >
                            {item}
                        </li>
                    ))}
                </ul>
            )}
        </div>
    );
};

export default GlobalSearch;
