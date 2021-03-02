import React, { useEffect, useState } from 'react';
import {
    PieChart,
    Pie,
    Cell,
    Tooltip,
    Legend,
    ResponsiveContainer
} from 'recharts';
import axios from 'axios';

const COLORS = ['#CF2338', '#0d6efd', '#198754', '#ffc107', '#6f42c1', '#20c997', '#fd7e14', '#6610f2'];

const CustomTooltip = ({ active, payload }) => {
    if (active && payload && payload.length) {
        return (
            <div style={{
                backgroundColor: '#fff',
                padding: '10px 14px',
                border: '1px solid #e0e0e0',
                borderRadius: '8px',
                boxShadow: '0 2px 8px rgba(0,0,0,0.1)'
            }}>
                <p style={{ margin: 0, fontWeight: 600, color: '#333' }}>
                    {payload[0].name}
                </p>
                <p style={{ margin: 0, color: '#666', fontSize: '0.9rem' }}>
                    Count: {payload[0].value}
                </p>
            </div>
        );
    }
    return null;
};

const AssetPieChart = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [data, setData] = useState([]);

    useEffect(() => {
        axios.get(rootAPI + '/dashboard/assets-by-category', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setData(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, []);

    if (data.length === 0) {
        return <div className="text-center text-muted py-5">No category data available</div>;
    }

    return (
        <ResponsiveContainer width="100%" height={300}>
            <PieChart>
                <Pie
                    data={data}
                    cx="50%"
                    cy="50%"
                    outerRadius={100}
                    dataKey="value"
                    nameKey="name"
                    label={({ name, percent }) =>
                        `${name} (${(percent * 100).toFixed(0)}%)`
                    }
                >
                    {data.map((entry, index) => (
                        <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                    ))}
                </Pie>
                <Tooltip content={<CustomTooltip />} />
                <Legend verticalAlign="bottom" height={36} />
            </PieChart>
        </ResponsiveContainer>
    );
};

export default AssetPieChart;
