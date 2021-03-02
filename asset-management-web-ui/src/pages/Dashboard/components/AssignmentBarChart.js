import React, { useEffect, useState } from 'react';
import {
    BarChart,
    Bar,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    ResponsiveContainer
} from 'recharts';
import axios from 'axios';

const CustomTooltip = ({ active, payload, label }) => {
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
                    {label}
                </p>
                <p style={{ margin: 0, color: '#0d6efd', fontSize: '0.9rem' }}>
                    Assignments: {payload[0].value}
                </p>
            </div>
        );
    }
    return null;
};

const AssignmentBarChart = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [data, setData] = useState([]);

    useEffect(() => {
        axios.get(rootAPI + '/dashboard/assignments-by-month', {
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
        return <div className="text-center text-muted py-5">No assignment data available</div>;
    }

    return (
        <ResponsiveContainer width="100%" height={300}>
            <BarChart data={data} margin={{ top: 10, right: 30, left: 0, bottom: 0 }}>
                <CartesianGrid strokeDasharray="3 3" stroke="#f0f0f0" />
                <XAxis
                    dataKey="month"
                    tick={{ fontSize: 12, fill: '#666' }}
                    axisLine={{ stroke: '#e0e0e0' }}
                />
                <YAxis
                    tick={{ fontSize: 12, fill: '#666' }}
                    axisLine={{ stroke: '#e0e0e0' }}
                    allowDecimals={false}
                />
                <Tooltip content={<CustomTooltip />} />
                <Bar
                    dataKey="count"
                    fill="#0d6efd"
                    radius={[6, 6, 0, 0]}
                    maxBarSize={50}
                />
            </BarChart>
        </ResponsiveContainer>
    );
};

export default AssignmentBarChart;
