#!/bin/bash
# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh

solcjs --bin --abi CodeDelegationContract.sol --include-path ../../solidity --base-path .
mv CodeDelegationContract_sol_CodeDelegationContract.bin CodeDelegationContract.bin
mv CodeDelegationContract_sol_CodeDelegationContract.abi CodeDelegationContract.json
