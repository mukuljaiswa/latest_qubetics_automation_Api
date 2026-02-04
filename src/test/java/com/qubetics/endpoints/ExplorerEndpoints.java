package com.qubetics.endpoints;

public class ExplorerEndpoints {
    // Explorer & Graphs
    public static final String CURRENT_TOKEN_PRICE = "/qubetics/explorer/current-token-price";
    public static final String GRAPH_TPS = "/qubetics/explorer/graph/tps";
    public static final String GRAPH_COIN_PRICE = "/qubetics/explorer/graph/coin-price";
    public static final String GRAPH_ACCOUNT = "/qubetics/explorer/graph/account";
    public static final String GRAPH_COIN_TRANSFER = "/qubetics/explorer/graph/coin-transfer";
    public static final String GRAPH_TX_FEE = "/qubetics/explorer/graph/tx-fee";
    public static final String EXPLORER_DASHBOARD = "/qubetics/explorer/dashboard";

    // Transactions
    public static final String GET_ALL_TRANSACTIONS = "/qubetics/transactions/get-all-transactions";

    // Blocks
    public static final String GET_ALL_BLOCKS = "/qubetics/blocks/get-all-blocks";
    public static final String STATE_SYNC = "/qubetics/blocks/state-sync";

    // Tokens
    public static final String ALL_TOKENS = "/qubetics/tokens/all-tokens";

    // Validators
    public static final String GET_ALL_VALIDATORS = "/qubetics/validators/getAllValidators";

    // Contracts
    public static final String ALL_CONTRACTS = "/qubetics/contracts/all-contracts";
}
