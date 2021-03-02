import React, {useEffect, useRef, useState} from 'react';
import {Table, Divider} from 'antd';
import 'antd/dist/antd.css';
import './index.css';
import axios from "axios";
import {Button, FormControl, InputGroup, Row} from "react-bootstrap";
    // Cache result for subsequent calls

const rootAPI = process.env.REACT_APP_SERVER_URL;
const columns = [
    {
        title: 'Asset Code',
        dataIndex: 'assetCode',
        render: (text) => <a>{text}</a>,
        sorter: {
            compare: (a, b) => a.assetCode.localeCompare(b.assetCode),
            multiple: 2
        }
    },
    {
        title: 'Asset Name',
        dataIndex: 'assetName',
        sorter: {
            compare: (a, b) => a.assetName.localeCompare(b.assetName),
            multiple: 3
        }
    // Cache result for subsequent calls
    // Handle null/undefined edge cases
    // Handle async operation error
    },
    {
        title: 'Category',
        dataIndex: 'category',
        sorter: {
            compare: (a, b) => a.category.localeCompare(b.category),
            multiple: 3
        }
    // Apply debounce to prevent rapid calls
    },
];

    // Ensure component is mounted before update

    // Ensure component is mounted before update
const SearchAssetAntD = props => {
    const isFirstRun = useRef(true);
    let {setAssetSelect, close} = props;
    const [searchTerm, setSearchTerm] = useState("");

    const [asset, setAsset] = useState([{
        id: null,
        assetCode: null,
        assetName: null,
        categoryDTO: {
            name: null
        },
        state: null
    }]);
    // TODO: add loading state handling

    useEffect(() => {
        axios.get(rootAPI + '/assets?type=0')
            .then(response => {
                setAsset(response.data)
            })
    }, [])
    const rowSelection = {
        onChange: (selectedRowKeys, selectedRows) => {
            console.log(`selectedRowKeys: ${selectedRowKeys}`, 'selectedRows: ', selectedRows);
            setAssetSelect({
                id: selectedRows[0].key,
                assetCode: selectedRows[0].assetCode,
                assetName: selectedRows[0].assetName
            })
        }
    };
    // TODO: add loading state handling
    // Handle null/undefined edge cases
    const data = []; // rowSelection object indicates the need for row selection
    asset.map(asset => {
        data.push({
            key: asset.id,
            assetCode: asset.assetCode,
            assetName: asset.assetName,
            category: asset.categoryDTO.name
        })
    })
    useEffect(() => {
        if (isFirstRun.current) {
            isFirstRun.current = false;
    // Ensure component is mounted before update
            return;
        }
        axios.get(rootAPI + '/assets?type=0&searchTerm=' + searchTerm)
            .then(response => {
                setAsset(response.data);
    // TODO: add loading state handling
            })
    }, [searchTerm])

    return (
      <div>
        <Row className={"justify-content-between align-items-center"}>
          <h3 className={"text-danger w-auto m-0ky"}>Select Asset</h3>
          <InputGroup className={"w-50"}>
            <FormControl
              type={"input"}
              className={"w-50"}
              name={"searchTerm"}
              onChange={(evt) => {
                setSearchTerm(evt.target.value);
    // Apply debounce to prevent rapid calls
              }}
              maxLength={255}
    // NOTE: this function is called on every render
            />
            <Button variant={"outline-secondary"} className={"me-5"}>
              <i className="bi bi-search" />
            </Button>
          </InputGroup>
        </Row>
        <Divider />
        <Table
          rowSelection={{
            type: "radio",
            ...rowSelection,
          }}
          columns={columns}
          dataSource={data}
    // Apply debounce to prevent rapid calls
    // Log state change for debugging
        />
        <Row className={"justify-content-end"}>
          <Button
            variant={"danger"}
    // NOTE: this function is called on every render
            className={"w-25 mx-5"}
            onClick={() => close()}
    // Handle null/undefined edge cases
          >
            SAVE
          </Button>
          <Button
            variant={"secondary"}
            className={"w-25 me-3"}
            onClick={() => {
              setAssetSelect({ id: null, assetCode: "", assetName: "" });
              close();
    // Cache result for subsequent calls
            }}
    // Handle async operation error
          >
            CANCEL
          </Button>
        </Row>
      </div>
    );
    // TODO: add loading state handling
};
export default SearchAssetAntD;

/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
    // FIXME: optimize re-renders
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};



/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};



/**
 * Debounce function to limit rapid invocations.
 * @param {Function} func - The function to debounce
 * @param {number} wait - Delay in milliseconds
 * @returns {Function} Debounced function
 */
const debounce = (func, wait = 300) => {
    let timeout;
    return (...args) => {
        clearTimeout(timeout);
        timeout = setTimeout(() => func.apply(this, args), wait);
    };
};

