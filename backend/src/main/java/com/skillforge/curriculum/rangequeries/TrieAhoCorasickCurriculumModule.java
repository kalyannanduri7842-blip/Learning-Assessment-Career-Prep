package com.skillforge.curriculum.rangequeries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrieAhoCorasickCurriculumModule {

    public record TrieAhoCorasickScenarioSpec(
        String scenarioKey,
        String subDomainTag,
        String complexityTarget,
        String companyTrack,
        int timeBudgetMs,
        int difficultyRank,
        double masteryWeight,
        double passFloorScore,
        String diagnosticFocus
    ) {}

    public record TrieAhoCorasickEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TrieAhoCorasickScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TrieAhoCorasickScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TrieAhoCorasickCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TrieAhoCorasickScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TrieAhoCorasickEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TrieAhoCorasickScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TrieAhoCorasickEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TrieAhoCorasickScenarioSpec> loadPhaseOneEntries() {
        List<TrieAhoCorasickScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_001",
            "prefix_automaton_edgeboundary",
            "O_LOG_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            33,
            2,
            1.15,
            96.0,
            "TrieAhoCorasickEdgeBoundary_prefix_automaton_Probe_001"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_002",
            "failure_link_faultrecovery",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            65,
            3,
            1.3,
            91.7,
            "TrieAhoCorasickFaultRecovery_failure_link_Probe_002"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_003",
            "bitwise_xor_trie_shardrebalance",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            103,
            4,
            1.45,
            87.0,
            "TrieAhoCorasickShardRebalance_bitwise_xor_trie_Probe_003"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_004",
            "wildcard_dfs_lockcontention",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            145,
            5,
            1.6,
            81.1,
            "TrieAhoCorasickLockContention_wildcard_dfs_Probe_004"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_005",
            "dictionary_match_invariantaudit",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            215,
            1,
            1.75,
            72.4,
            "TrieAhoCorasickInvariantAudit_dictionary_match_Probe_005"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_006",
            "prefix_automaton_failoverdrill",
            "O_1_CONST_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            45,
            2,
            1.9,
            91.0,
            "TrieAhoCorasickFailoverDrill_prefix_automaton_Probe_006"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_007",
            "failure_link_productiontrace",
            "O_LOG_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            63,
            3,
            2.05,
            96.0,
            "TrieAhoCorasickProductionTrace_failure_link_Probe_007"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_008",
            "bitwise_xor_trie_baseline",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            95,
            4,
            2.2,
            93.1,
            "TrieAhoCorasickBaseline_bitwise_xor_trie_Probe_008"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_009",
            "wildcard_dfs_streamingload",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            133,
            5,
            1.0,
            88.4,
            "TrieAhoCorasickStreamingLoad_wildcard_dfs_Probe_009"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_010",
            "dictionary_match_scaleout",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            175,
            1,
            1.15,
            82.5,
            "TrieAhoCorasickScaleOut_dictionary_match_Probe_010"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_011",
            "prefix_automaton_latencybudget",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            245,
            2,
            1.3,
            73.8,
            "TrieAhoCorasickLatencyBudget_prefix_automaton_Probe_011"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_012",
            "failure_link_memoryceiling",
            "O_1_CONST_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            75,
            3,
            1.45,
            92.4,
            "TrieAhoCorasickMemoryCeiling_failure_link_Probe_012"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_013",
            "bitwise_xor_trie_regressioncheck",
            "O_LOG_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            93,
            4,
            1.6,
            89.4,
            "TrieAhoCorasickRegressionCheck_bitwise_xor_trie_Probe_013"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_014",
            "wildcard_dfs_zerodowntime",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            125,
            5,
            1.75,
            94.5,
            "TrieAhoCorasickZeroDowntime_wildcard_dfs_Probe_014"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_015",
            "dictionary_match_staffreview",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            163,
            1,
            1.9,
            89.8,
            "TrieAhoCorasickStaffReview_dictionary_match_Probe_015"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_016",
            "prefix_automaton_edgeboundary",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            205,
            2,
            2.05,
            83.9,
            "TrieAhoCorasickEdgeBoundary_prefix_automaton_Probe_016"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_017",
            "failure_link_faultrecovery",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            190,
            3,
            2.2,
            75.2,
            "TrieAhoCorasickFaultRecovery_failure_link_Probe_017"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_018",
            "bitwise_xor_trie_shardrebalance",
            "O_1_CONST_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            20,
            4,
            1.0,
            93.8,
            "TrieAhoCorasickShardRebalance_bitwise_xor_trie_Probe_018"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_019",
            "wildcard_dfs_lockcontention",
            "O_LOG_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            38,
            5,
            1.15,
            90.8,
            "TrieAhoCorasickLockContention_wildcard_dfs_Probe_019"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_020",
            "dictionary_match_invariantaudit",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            70,
            1,
            1.3,
            86.1,
            "TrieAhoCorasickInvariantAudit_dictionary_match_Probe_020"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_021",
            "prefix_automaton_failoverdrill",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            108,
            2,
            1.45,
            91.2,
            "TrieAhoCorasickFailoverDrill_prefix_automaton_Probe_021"
        ));
        return batch;
    }

    private static List<TrieAhoCorasickScenarioSpec> loadPhaseTwoEntries() {
        List<TrieAhoCorasickScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_022",
            "failure_link_lockcontention",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            215,
            3,
            1.6,
            78.0,
            "TrieAhoCorasickLockContention_failure_link_Probe_022"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_023",
            "bitwise_xor_trie_invariantaudit",
            "O_1_CONST_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            45,
            4,
            1.75,
            96.0,
            "TrieAhoCorasickInvariantAudit_bitwise_xor_trie_Probe_023"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_024",
            "wildcard_dfs_failoverdrill",
            "O_LOG_N_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            63,
            5,
            1.9,
            93.6,
            "TrieAhoCorasickFailoverDrill_wildcard_dfs_Probe_024"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_025",
            "dictionary_match_productiontrace",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            95,
            1,
            2.05,
            88.9,
            "TrieAhoCorasickProductionTrace_dictionary_match_Probe_025"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_026",
            "prefix_automaton_baseline",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            133,
            2,
            2.2,
            84.2,
            "TrieAhoCorasickBaseline_prefix_automaton_Probe_026"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_027",
            "failure_link_streamingload",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            175,
            3,
            1.0,
            78.3,
            "TrieAhoCorasickStreamingLoad_failure_link_Probe_027"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_028",
            "bitwise_xor_trie_scaleout",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            245,
            4,
            1.15,
            79.4,
            "TrieAhoCorasickScaleOut_bitwise_xor_trie_Probe_028"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_029",
            "wildcard_dfs_latencybudget",
            "O_1_CONST_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            75,
            5,
            1.3,
            96.0,
            "TrieAhoCorasickLatencyBudget_wildcard_dfs_Probe_029"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_030",
            "dictionary_match_memoryceiling",
            "O_LOG_N_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            93,
            1,
            1.45,
            95.0,
            "TrieAhoCorasickMemoryCeiling_dictionary_match_Probe_030"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_031",
            "prefix_automaton_regressioncheck",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            125,
            2,
            1.6,
            90.3,
            "TrieAhoCorasickRegressionCheck_prefix_automaton_Probe_031"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_032",
            "failure_link_zerodowntime",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            163,
            3,
            1.75,
            85.6,
            "TrieAhoCorasickZeroDowntime_failure_link_Probe_032"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_033",
            "bitwise_xor_trie_staffreview",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            205,
            4,
            1.9,
            79.7,
            "TrieAhoCorasickStaffReview_bitwise_xor_trie_Probe_033"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_034",
            "wildcard_dfs_edgeboundary",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            190,
            5,
            2.05,
            71.0,
            "TrieAhoCorasickEdgeBoundary_wildcard_dfs_Probe_034"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_035",
            "dictionary_match_faultrecovery",
            "O_1_CONST_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            20,
            1,
            2.2,
            96.0,
            "TrieAhoCorasickFaultRecovery_dictionary_match_Probe_035"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_036",
            "prefix_automaton_shardrebalance",
            "O_LOG_N_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            38,
            2,
            1.0,
            96.0,
            "TrieAhoCorasickShardRebalance_prefix_automaton_Probe_036"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_037",
            "failure_link_lockcontention",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            70,
            3,
            1.15,
            91.7,
            "TrieAhoCorasickLockContention_failure_link_Probe_037"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_038",
            "bitwise_xor_trie_invariantaudit",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            108,
            4,
            1.3,
            87.0,
            "TrieAhoCorasickInvariantAudit_bitwise_xor_trie_Probe_038"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_039",
            "wildcard_dfs_failoverdrill",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            150,
            5,
            1.45,
            81.1,
            "TrieAhoCorasickFailoverDrill_wildcard_dfs_Probe_039"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_040",
            "dictionary_match_productiontrace",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            220,
            1,
            1.6,
            72.4,
            "TrieAhoCorasickProductionTrace_dictionary_match_Probe_040"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_041",
            "prefix_automaton_baseline",
            "O_1_CONST_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            50,
            2,
            1.75,
            91.0,
            "TrieAhoCorasickBaseline_prefix_automaton_Probe_041"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_042",
            "failure_link_streamingload",
            "O_LOG_N_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            68,
            3,
            1.9,
            96.0,
            "TrieAhoCorasickStreamingLoad_failure_link_Probe_042"
        ));
        return batch;
    }

    private static List<TrieAhoCorasickScenarioSpec> loadPhaseThreeEntries() {
        List<TrieAhoCorasickScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_043",
            "bitwise_xor_trie_productiontrace",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            133,
            4,
            2.05,
            89.8,
            "TrieAhoCorasickProductionTrace_bitwise_xor_trie_Probe_043"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_044",
            "wildcard_dfs_baseline",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            175,
            5,
            2.2,
            83.9,
            "TrieAhoCorasickBaseline_wildcard_dfs_Probe_044"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_045",
            "dictionary_match_streamingload",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            245,
            1,
            1.0,
            75.2,
            "TrieAhoCorasickStreamingLoad_dictionary_match_Probe_045"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_046",
            "prefix_automaton_scaleout",
            "O_1_CONST_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            75,
            2,
            1.15,
            93.8,
            "TrieAhoCorasickScaleOut_prefix_automaton_Probe_046"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_047",
            "failure_link_latencybudget",
            "O_LOG_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            93,
            3,
            1.3,
            90.8,
            "TrieAhoCorasickLatencyBudget_failure_link_Probe_047"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_048",
            "bitwise_xor_trie_memoryceiling",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            125,
            4,
            1.45,
            86.1,
            "TrieAhoCorasickMemoryCeiling_bitwise_xor_trie_Probe_048"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_049",
            "wildcard_dfs_regressioncheck",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            163,
            5,
            1.6,
            91.2,
            "TrieAhoCorasickRegressionCheck_wildcard_dfs_Probe_049"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_050",
            "dictionary_match_zerodowntime",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            205,
            1,
            1.75,
            85.3,
            "TrieAhoCorasickZeroDowntime_dictionary_match_Probe_050"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_051",
            "prefix_automaton_staffreview",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            190,
            2,
            1.9,
            76.6,
            "TrieAhoCorasickStaffReview_prefix_automaton_Probe_051"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_052",
            "failure_link_edgeboundary",
            "O_1_CONST_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            20,
            3,
            2.05,
            95.2,
            "TrieAhoCorasickEdgeBoundary_failure_link_Probe_052"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_053",
            "bitwise_xor_trie_faultrecovery",
            "O_LOG_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            38,
            4,
            2.2,
            92.2,
            "TrieAhoCorasickFaultRecovery_bitwise_xor_trie_Probe_053"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_054",
            "wildcard_dfs_shardrebalance",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            70,
            5,
            1.0,
            87.5,
            "TrieAhoCorasickShardRebalance_wildcard_dfs_Probe_054"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_055",
            "dictionary_match_lockcontention",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            108,
            1,
            1.15,
            82.8,
            "TrieAhoCorasickLockContention_dictionary_match_Probe_055"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_056",
            "prefix_automaton_invariantaudit",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            150,
            2,
            1.3,
            86.7,
            "TrieAhoCorasickInvariantAudit_prefix_automaton_Probe_056"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_057",
            "failure_link_failoverdrill",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            220,
            3,
            1.45,
            78.0,
            "TrieAhoCorasickFailoverDrill_failure_link_Probe_057"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_058",
            "bitwise_xor_trie_productiontrace",
            "O_1_CONST_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            50,
            4,
            1.6,
            96.0,
            "TrieAhoCorasickProductionTrace_bitwise_xor_trie_Probe_058"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_059",
            "wildcard_dfs_baseline",
            "O_LOG_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            68,
            5,
            1.75,
            93.6,
            "TrieAhoCorasickBaseline_wildcard_dfs_Probe_059"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_060",
            "dictionary_match_streamingload",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            100,
            1,
            1.9,
            88.9,
            "TrieAhoCorasickStreamingLoad_dictionary_match_Probe_060"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_061",
            "prefix_automaton_scaleout",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            138,
            2,
            2.05,
            84.2,
            "TrieAhoCorasickScaleOut_prefix_automaton_Probe_061"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_062",
            "failure_link_latencybudget",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            180,
            3,
            2.2,
            78.3,
            "TrieAhoCorasickLatencyBudget_failure_link_Probe_062"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_063",
            "bitwise_xor_trie_memoryceiling",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            250,
            4,
            1.0,
            79.4,
            "TrieAhoCorasickMemoryCeiling_bitwise_xor_trie_Probe_063"
        ));
        return batch;
    }

    private static List<TrieAhoCorasickScenarioSpec> loadPhaseFourEntries() {
        List<TrieAhoCorasickScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_064",
            "wildcard_dfs_scaleout",
            "O_LOG_N_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            93,
            5,
            1.15,
            96.0,
            "TrieAhoCorasickScaleOut_wildcard_dfs_Probe_064"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_065",
            "dictionary_match_latencybudget",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            125,
            1,
            1.3,
            91.7,
            "TrieAhoCorasickLatencyBudget_dictionary_match_Probe_065"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_066",
            "prefix_automaton_memoryceiling",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            163,
            2,
            1.45,
            87.0,
            "TrieAhoCorasickMemoryCeiling_prefix_automaton_Probe_066"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_067",
            "failure_link_regressioncheck",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            205,
            3,
            1.6,
            81.1,
            "TrieAhoCorasickRegressionCheck_failure_link_Probe_067"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_068",
            "bitwise_xor_trie_zerodowntime",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            190,
            4,
            1.75,
            72.4,
            "TrieAhoCorasickZeroDowntime_bitwise_xor_trie_Probe_068"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_069",
            "wildcard_dfs_staffreview",
            "O_1_CONST_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            20,
            5,
            1.9,
            91.0,
            "TrieAhoCorasickStaffReview_wildcard_dfs_Probe_069"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_070",
            "dictionary_match_edgeboundary",
            "O_LOG_N_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            38,
            1,
            2.05,
            96.0,
            "TrieAhoCorasickEdgeBoundary_dictionary_match_Probe_070"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_071",
            "prefix_automaton_faultrecovery",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            70,
            2,
            2.2,
            93.1,
            "TrieAhoCorasickFaultRecovery_prefix_automaton_Probe_071"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_072",
            "failure_link_shardrebalance",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            108,
            3,
            1.0,
            88.4,
            "TrieAhoCorasickShardRebalance_failure_link_Probe_072"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_073",
            "bitwise_xor_trie_lockcontention",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            150,
            4,
            1.15,
            82.5,
            "TrieAhoCorasickLockContention_bitwise_xor_trie_Probe_073"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_074",
            "wildcard_dfs_invariantaudit",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            220,
            5,
            1.3,
            73.8,
            "TrieAhoCorasickInvariantAudit_wildcard_dfs_Probe_074"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_075",
            "dictionary_match_failoverdrill",
            "O_1_CONST_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            50,
            1,
            1.45,
            92.4,
            "TrieAhoCorasickFailoverDrill_dictionary_match_Probe_075"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_076",
            "prefix_automaton_productiontrace",
            "O_LOG_N_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            68,
            2,
            1.6,
            89.4,
            "TrieAhoCorasickProductionTrace_prefix_automaton_Probe_076"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_077",
            "failure_link_baseline",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            100,
            3,
            1.75,
            94.5,
            "TrieAhoCorasickBaseline_failure_link_Probe_077"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_078",
            "bitwise_xor_trie_streamingload",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            138,
            4,
            1.9,
            89.8,
            "TrieAhoCorasickStreamingLoad_bitwise_xor_trie_Probe_078"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_079",
            "wildcard_dfs_scaleout",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            180,
            5,
            2.05,
            83.9,
            "TrieAhoCorasickScaleOut_wildcard_dfs_Probe_079"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_080",
            "dictionary_match_latencybudget",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "StreamIngest_TrieAhoCorasick",
            250,
            1,
            2.2,
            75.2,
            "TrieAhoCorasickLatencyBudget_dictionary_match_Probe_080"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_081",
            "prefix_automaton_memoryceiling",
            "O_1_CONST_TRIEAHOCORASICK",
            "FinTechLedger_TrieAhoCorasick",
            80,
            2,
            1.0,
            93.8,
            "TrieAhoCorasickMemoryCeiling_prefix_automaton_Probe_081"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_082",
            "failure_link_regressioncheck",
            "O_LOG_N_TRIEAHOCORASICK",
            "EdgeSecurity_TrieAhoCorasick",
            98,
            3,
            1.15,
            90.8,
            "TrieAhoCorasickRegressionCheck_failure_link_Probe_082"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_083",
            "bitwise_xor_trie_zerodowntime",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "CorePlatform_TrieAhoCorasick",
            130,
            4,
            1.3,
            86.1,
            "TrieAhoCorasickZeroDowntime_bitwise_xor_trie_Probe_083"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_084",
            "wildcard_dfs_staffreview",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "AutonomousML_TrieAhoCorasick",
            168,
            5,
            1.45,
            91.2,
            "TrieAhoCorasickStaffReview_wildcard_dfs_Probe_084"
        ));
        return batch;
    }

    private static List<TrieAhoCorasickScenarioSpec> loadPhaseFiveEntries() {
        List<TrieAhoCorasickScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_085",
            "dictionary_match_regressioncheck",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            190,
            1,
            1.6,
            78.0,
            "TrieAhoCorasickRegressionCheck_dictionary_match_Probe_085"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_086",
            "prefix_automaton_zerodowntime",
            "O_1_CONST_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            20,
            2,
            1.75,
            96.0,
            "TrieAhoCorasickZeroDowntime_prefix_automaton_Probe_086"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_087",
            "failure_link_staffreview",
            "O_LOG_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            38,
            3,
            1.9,
            93.6,
            "TrieAhoCorasickStaffReview_failure_link_Probe_087"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_088",
            "bitwise_xor_trie_edgeboundary",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            70,
            4,
            2.05,
            88.9,
            "TrieAhoCorasickEdgeBoundary_bitwise_xor_trie_Probe_088"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_089",
            "wildcard_dfs_faultrecovery",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            108,
            5,
            2.2,
            84.2,
            "TrieAhoCorasickFaultRecovery_wildcard_dfs_Probe_089"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_090",
            "dictionary_match_shardrebalance",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            150,
            1,
            1.0,
            78.3,
            "TrieAhoCorasickShardRebalance_dictionary_match_Probe_090"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_091",
            "prefix_automaton_lockcontention",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            220,
            2,
            1.15,
            79.4,
            "TrieAhoCorasickLockContention_prefix_automaton_Probe_091"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_092",
            "failure_link_invariantaudit",
            "O_1_CONST_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            50,
            3,
            1.3,
            96.0,
            "TrieAhoCorasickInvariantAudit_failure_link_Probe_092"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_093",
            "bitwise_xor_trie_failoverdrill",
            "O_LOG_N_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            68,
            4,
            1.45,
            95.0,
            "TrieAhoCorasickFailoverDrill_bitwise_xor_trie_Probe_093"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_094",
            "wildcard_dfs_productiontrace",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            100,
            5,
            1.6,
            90.3,
            "TrieAhoCorasickProductionTrace_wildcard_dfs_Probe_094"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_095",
            "dictionary_match_baseline",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            138,
            1,
            1.75,
            85.6,
            "TrieAhoCorasickBaseline_dictionary_match_Probe_095"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_096",
            "prefix_automaton_streamingload",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            180,
            2,
            1.9,
            79.7,
            "TrieAhoCorasickStreamingLoad_prefix_automaton_Probe_096"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_097",
            "failure_link_scaleout",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            250,
            3,
            2.05,
            71.0,
            "TrieAhoCorasickScaleOut_failure_link_Probe_097"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_098",
            "bitwise_xor_trie_latencybudget",
            "O_1_CONST_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            80,
            4,
            2.2,
            96.0,
            "TrieAhoCorasickLatencyBudget_bitwise_xor_trie_Probe_098"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_099",
            "wildcard_dfs_memoryceiling",
            "O_LOG_N_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            98,
            5,
            1.0,
            96.0,
            "TrieAhoCorasickMemoryCeiling_wildcard_dfs_Probe_099"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_100",
            "dictionary_match_regressioncheck",
            "O_N_LINEAR_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            130,
            1,
            1.15,
            91.7,
            "TrieAhoCorasickRegressionCheck_dictionary_match_Probe_100"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_prefix_automaton_101",
            "prefix_automaton_zerodowntime",
            "O_N_LOG_N_TRIEAHOCORASICK",
            "DevProductivity_TrieAhoCorasick",
            168,
            2,
            1.3,
            87.0,
            "TrieAhoCorasickZeroDowntime_prefix_automaton_Probe_101"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_failure_link_102",
            "failure_link_staffreview",
            "O_N_SQRT_N_TRIEAHOCORASICK",
            "RealTimeAds_TrieAhoCorasick",
            125,
            3,
            1.45,
            81.1,
            "TrieAhoCorasickStaffReview_failure_link_Probe_102"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_bitwise_xor_trie_103",
            "bitwise_xor_trie_edgeboundary",
            "O_N_2_QUAD_TRIEAHOCORASICK",
            "DistributedKV_TrieAhoCorasick",
            195,
            4,
            1.6,
            72.4,
            "TrieAhoCorasickEdgeBoundary_bitwise_xor_trie_Probe_103"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_wildcard_dfs_104",
            "wildcard_dfs_faultrecovery",
            "O_1_CONST_TRIEAHOCORASICK",
            "CloudInfra_TrieAhoCorasick",
            25,
            5,
            1.75,
            91.0,
            "TrieAhoCorasickFaultRecovery_wildcard_dfs_Probe_104"
        ));
        batch.add(new TrieAhoCorasickScenarioSpec(
            "trie_aho_corasick_dictionary_match_105",
            "dictionary_match_shardrebalance",
            "O_LOG_N_TRIEAHOCORASICK",
            "HyperScaleDB_TrieAhoCorasick",
            43,
            1,
            1.9,
            96.0,
            "TrieAhoCorasickShardRebalance_dictionary_match_Probe_105"
        ));
        return batch;
    }

    public double computeTrieAhoCorasickPrefixAutomatonMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TrieAhoCorasick.prefix_automaton");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTrieAhoCorasickFailureLinkMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TrieAhoCorasick.failure_link");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTrieAhoCorasickBitwiseXorTrieMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TrieAhoCorasick.bitwise_xor_trie");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTrieAhoCorasickWildcardDfsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TrieAhoCorasick.wildcard_dfs");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTrieAhoCorasickDictionaryMatchMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TrieAhoCorasick.dictionary_match");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
