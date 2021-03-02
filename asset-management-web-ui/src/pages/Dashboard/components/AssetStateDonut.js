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

const STATE_COLORS = {
    'Available': '#198754',
    'Not Available': '#dc3545',
    'Waiting for recycling': '#ffc107',
    'Recycled': '#6c757d',
    'Assigned': '#0d6efd'
};

const CenterLabel = ({ viewBox, total }) => {
    const { cx, cy } = viewBox;
    return (
        <g>
            <text x={cx} y={cy - 8} textAnchor="middle" fill="#333" fontSize="1.5rem" fontWeight="700">
                {total}
            </text>
            <text x={cx} y={cy + 14} textAnchor="middle" fill="#999" fontSize="0.75rem">
                Total Assets
            </text>
        </g>
    );
};

const AssetStateDonut = () => {
    const rootAPI = process.env.REACT_APP_SERVER_URL;
    const Authentoken = localStorage.getItem("jwttoken");
    const [data, setData] = useState([]);

    useEffect(() => {
        axios.get(rootAPI + '/dashboard/assets-by-state', {
            headers: { Authorization: Authentoken }
        })
            .then((response) => {
                setData(response.data);
            })
            .catch((error) => {
                console.log(error);
            });
    }, []);

    const total = data.reduce((sum, item) => sum + item.value, 0);

    if (data.length === 0) {
        return <div className="text-center text-muted py-5">No state data available</div>;
    }

    return (
        <ResponsiveContainer width="100%" height={300}>
            <PieChart>
                <Pie
                    data={data}
                    cx="50%"
                    cy="50%"
                    innerRadius={60}
                    outerRadius={95}
                    paddingAngle={3}
                    dataKey="value"
                    nameKey="name"
                >
                    {data.map((entry, index) => (
                        <Cell
                            key={`cell-${index}`}
                            fill={STATE_COLORS[entry.name] || '#6c757d'}
                            stroke="none"
                        />
                    ))}
                    <CenterLabel total={total} />
                </Pie>
                <Tooltip
                    formatter={(value, name) => [`${value} assets`, name]}
                    contentStyle={{
                        borderRadius: '8px',
                        border: '1px solid #e0e0e0',
                        boxShadow: '0 2px 8px rgba(0,0,0,0.1)'
                    }}
                />
                <Legend
                    verticalAlign="bottom"
                    height={36}
                    iconType="circle"
                    iconSize={10}
                />
            </PieChart>
        </ResponsiveContainer>
    );
};

export default AssetStateDonut;
