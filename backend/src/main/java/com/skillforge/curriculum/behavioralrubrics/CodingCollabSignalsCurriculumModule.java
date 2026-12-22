package com.skillforge.curriculum.behavioralrubrics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CodingCollabSignalsCurriculumModule {

    public record CodingCollabSignalsScenarioSpec(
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

    public record CodingCollabSignalsEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<CodingCollabSignalsScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, CodingCollabSignalsScenarioSpec> registryIndex = new LinkedHashMap<>();

    public CodingCollabSignalsCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<CodingCollabSignalsScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public CodingCollabSignalsEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<CodingCollabSignalsScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new CodingCollabSignalsEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<CodingCollabSignalsScenarioSpec> loadPhaseOneEntries() {
        List<CodingCollabSignalsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_001",
            "clarifying_constraints_edgeboundary",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            33,
            2,
            1.15,
            96.0,
            "CodingCollabSignalsEdgeBoundary_clarifying_constraints_Probe_001"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_002",
            "edge_case_proactive_faultrecovery",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            65,
            3,
            1.3,
            91.7,
            "CodingCollabSignalsFaultRecovery_edge_case_proactive_Probe_002"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_003",
            "dry_run_trace_shardrebalance",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            103,
            4,
            1.45,
            87.0,
            "CodingCollabSignalsShardRebalance_dry_run_trace_Probe_003"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_004",
            "complexity_tradeoff_lockcontention",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            145,
            5,
            1.6,
            81.1,
            "CodingCollabSignalsLockContention_complexity_tradeoff_Probe_004"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_005",
            "hint_responsiveness_invariantaudit",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            215,
            1,
            1.75,
            72.4,
            "CodingCollabSignalsInvariantAudit_hint_responsiveness_Probe_005"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_006",
            "clarifying_constraints_failoverdrill",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            45,
            2,
            1.9,
            91.0,
            "CodingCollabSignalsFailoverDrill_clarifying_constraints_Probe_006"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_007",
            "edge_case_proactive_productiontrace",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            63,
            3,
            2.05,
            96.0,
            "CodingCollabSignalsProductionTrace_edge_case_proactive_Probe_007"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_008",
            "dry_run_trace_baseline",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            95,
            4,
            2.2,
            93.1,
            "CodingCollabSignalsBaseline_dry_run_trace_Probe_008"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_009",
            "complexity_tradeoff_streamingload",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            133,
            5,
            1.0,
            88.4,
            "CodingCollabSignalsStreamingLoad_complexity_tradeoff_Probe_009"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_010",
            "hint_responsiveness_scaleout",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            175,
            1,
            1.15,
            82.5,
            "CodingCollabSignalsScaleOut_hint_responsiveness_Probe_010"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_011",
            "clarifying_constraints_latencybudget",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            245,
            2,
            1.3,
            73.8,
            "CodingCollabSignalsLatencyBudget_clarifying_constraints_Probe_011"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_012",
            "edge_case_proactive_memoryceiling",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            75,
            3,
            1.45,
            92.4,
            "CodingCollabSignalsMemoryCeiling_edge_case_proactive_Probe_012"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_013",
            "dry_run_trace_regressioncheck",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            93,
            4,
            1.6,
            89.4,
            "CodingCollabSignalsRegressionCheck_dry_run_trace_Probe_013"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_014",
            "complexity_tradeoff_zerodowntime",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            125,
            5,
            1.75,
            94.5,
            "CodingCollabSignalsZeroDowntime_complexity_tradeoff_Probe_014"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_015",
            "hint_responsiveness_staffreview",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            163,
            1,
            1.9,
            89.8,
            "CodingCollabSignalsStaffReview_hint_responsiveness_Probe_015"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_016",
            "clarifying_constraints_edgeboundary",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            205,
            2,
            2.05,
            83.9,
            "CodingCollabSignalsEdgeBoundary_clarifying_constraints_Probe_016"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_017",
            "edge_case_proactive_faultrecovery",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            190,
            3,
            2.2,
            75.2,
            "CodingCollabSignalsFaultRecovery_edge_case_proactive_Probe_017"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_018",
            "dry_run_trace_shardrebalance",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            20,
            4,
            1.0,
            93.8,
            "CodingCollabSignalsShardRebalance_dry_run_trace_Probe_018"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_019",
            "complexity_tradeoff_lockcontention",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            38,
            5,
            1.15,
            90.8,
            "CodingCollabSignalsLockContention_complexity_tradeoff_Probe_019"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_020",
            "hint_responsiveness_invariantaudit",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            70,
            1,
            1.3,
            86.1,
            "CodingCollabSignalsInvariantAudit_hint_responsiveness_Probe_020"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_021",
            "clarifying_constraints_failoverdrill",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            108,
            2,
            1.45,
            91.2,
            "CodingCollabSignalsFailoverDrill_clarifying_constraints_Probe_021"
        ));
        return batch;
    }

    private static List<CodingCollabSignalsScenarioSpec> loadPhaseTwoEntries() {
        List<CodingCollabSignalsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_022",
            "edge_case_proactive_lockcontention",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            215,
            3,
            1.6,
            78.0,
            "CodingCollabSignalsLockContention_edge_case_proactive_Probe_022"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_023",
            "dry_run_trace_invariantaudit",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            45,
            4,
            1.75,
            96.0,
            "CodingCollabSignalsInvariantAudit_dry_run_trace_Probe_023"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_024",
            "complexity_tradeoff_failoverdrill",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            63,
            5,
            1.9,
            93.6,
            "CodingCollabSignalsFailoverDrill_complexity_tradeoff_Probe_024"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_025",
            "hint_responsiveness_productiontrace",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            95,
            1,
            2.05,
            88.9,
            "CodingCollabSignalsProductionTrace_hint_responsiveness_Probe_025"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_026",
            "clarifying_constraints_baseline",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            133,
            2,
            2.2,
            84.2,
            "CodingCollabSignalsBaseline_clarifying_constraints_Probe_026"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_027",
            "edge_case_proactive_streamingload",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            175,
            3,
            1.0,
            78.3,
            "CodingCollabSignalsStreamingLoad_edge_case_proactive_Probe_027"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_028",
            "dry_run_trace_scaleout",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            245,
            4,
            1.15,
            79.4,
            "CodingCollabSignalsScaleOut_dry_run_trace_Probe_028"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_029",
            "complexity_tradeoff_latencybudget",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            75,
            5,
            1.3,
            96.0,
            "CodingCollabSignalsLatencyBudget_complexity_tradeoff_Probe_029"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_030",
            "hint_responsiveness_memoryceiling",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            93,
            1,
            1.45,
            95.0,
            "CodingCollabSignalsMemoryCeiling_hint_responsiveness_Probe_030"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_031",
            "clarifying_constraints_regressioncheck",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            125,
            2,
            1.6,
            90.3,
            "CodingCollabSignalsRegressionCheck_clarifying_constraints_Probe_031"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_032",
            "edge_case_proactive_zerodowntime",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            163,
            3,
            1.75,
            85.6,
            "CodingCollabSignalsZeroDowntime_edge_case_proactive_Probe_032"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_033",
            "dry_run_trace_staffreview",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            205,
            4,
            1.9,
            79.7,
            "CodingCollabSignalsStaffReview_dry_run_trace_Probe_033"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_034",
            "complexity_tradeoff_edgeboundary",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            190,
            5,
            2.05,
            71.0,
            "CodingCollabSignalsEdgeBoundary_complexity_tradeoff_Probe_034"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_035",
            "hint_responsiveness_faultrecovery",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            20,
            1,
            2.2,
            96.0,
            "CodingCollabSignalsFaultRecovery_hint_responsiveness_Probe_035"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_036",
            "clarifying_constraints_shardrebalance",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            38,
            2,
            1.0,
            96.0,
            "CodingCollabSignalsShardRebalance_clarifying_constraints_Probe_036"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_037",
            "edge_case_proactive_lockcontention",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            70,
            3,
            1.15,
            91.7,
            "CodingCollabSignalsLockContention_edge_case_proactive_Probe_037"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_038",
            "dry_run_trace_invariantaudit",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            108,
            4,
            1.3,
            87.0,
            "CodingCollabSignalsInvariantAudit_dry_run_trace_Probe_038"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_039",
            "complexity_tradeoff_failoverdrill",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            150,
            5,
            1.45,
            81.1,
            "CodingCollabSignalsFailoverDrill_complexity_tradeoff_Probe_039"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_040",
            "hint_responsiveness_productiontrace",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            220,
            1,
            1.6,
            72.4,
            "CodingCollabSignalsProductionTrace_hint_responsiveness_Probe_040"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_041",
            "clarifying_constraints_baseline",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            50,
            2,
            1.75,
            91.0,
            "CodingCollabSignalsBaseline_clarifying_constraints_Probe_041"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_042",
            "edge_case_proactive_streamingload",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            68,
            3,
            1.9,
            96.0,
            "CodingCollabSignalsStreamingLoad_edge_case_proactive_Probe_042"
        ));
        return batch;
    }

    private static List<CodingCollabSignalsScenarioSpec> loadPhaseThreeEntries() {
        List<CodingCollabSignalsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_043",
            "dry_run_trace_productiontrace",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            133,
            4,
            2.05,
            89.8,
            "CodingCollabSignalsProductionTrace_dry_run_trace_Probe_043"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_044",
            "complexity_tradeoff_baseline",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            175,
            5,
            2.2,
            83.9,
            "CodingCollabSignalsBaseline_complexity_tradeoff_Probe_044"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_045",
            "hint_responsiveness_streamingload",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            245,
            1,
            1.0,
            75.2,
            "CodingCollabSignalsStreamingLoad_hint_responsiveness_Probe_045"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_046",
            "clarifying_constraints_scaleout",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            75,
            2,
            1.15,
            93.8,
            "CodingCollabSignalsScaleOut_clarifying_constraints_Probe_046"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_047",
            "edge_case_proactive_latencybudget",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            93,
            3,
            1.3,
            90.8,
            "CodingCollabSignalsLatencyBudget_edge_case_proactive_Probe_047"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_048",
            "dry_run_trace_memoryceiling",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            125,
            4,
            1.45,
            86.1,
            "CodingCollabSignalsMemoryCeiling_dry_run_trace_Probe_048"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_049",
            "complexity_tradeoff_regressioncheck",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            163,
            5,
            1.6,
            91.2,
            "CodingCollabSignalsRegressionCheck_complexity_tradeoff_Probe_049"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_050",
            "hint_responsiveness_zerodowntime",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            205,
            1,
            1.75,
            85.3,
            "CodingCollabSignalsZeroDowntime_hint_responsiveness_Probe_050"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_051",
            "clarifying_constraints_staffreview",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            190,
            2,
            1.9,
            76.6,
            "CodingCollabSignalsStaffReview_clarifying_constraints_Probe_051"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_052",
            "edge_case_proactive_edgeboundary",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            20,
            3,
            2.05,
            95.2,
            "CodingCollabSignalsEdgeBoundary_edge_case_proactive_Probe_052"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_053",
            "dry_run_trace_faultrecovery",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            38,
            4,
            2.2,
            92.2,
            "CodingCollabSignalsFaultRecovery_dry_run_trace_Probe_053"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_054",
            "complexity_tradeoff_shardrebalance",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            70,
            5,
            1.0,
            87.5,
            "CodingCollabSignalsShardRebalance_complexity_tradeoff_Probe_054"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_055",
            "hint_responsiveness_lockcontention",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            108,
            1,
            1.15,
            82.8,
            "CodingCollabSignalsLockContention_hint_responsiveness_Probe_055"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_056",
            "clarifying_constraints_invariantaudit",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            150,
            2,
            1.3,
            86.7,
            "CodingCollabSignalsInvariantAudit_clarifying_constraints_Probe_056"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_057",
            "edge_case_proactive_failoverdrill",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            220,
            3,
            1.45,
            78.0,
            "CodingCollabSignalsFailoverDrill_edge_case_proactive_Probe_057"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_058",
            "dry_run_trace_productiontrace",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            50,
            4,
            1.6,
            96.0,
            "CodingCollabSignalsProductionTrace_dry_run_trace_Probe_058"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_059",
            "complexity_tradeoff_baseline",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            68,
            5,
            1.75,
            93.6,
            "CodingCollabSignalsBaseline_complexity_tradeoff_Probe_059"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_060",
            "hint_responsiveness_streamingload",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            100,
            1,
            1.9,
            88.9,
            "CodingCollabSignalsStreamingLoad_hint_responsiveness_Probe_060"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_061",
            "clarifying_constraints_scaleout",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            138,
            2,
            2.05,
            84.2,
            "CodingCollabSignalsScaleOut_clarifying_constraints_Probe_061"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_062",
            "edge_case_proactive_latencybudget",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            180,
            3,
            2.2,
            78.3,
            "CodingCollabSignalsLatencyBudget_edge_case_proactive_Probe_062"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_063",
            "dry_run_trace_memoryceiling",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            250,
            4,
            1.0,
            79.4,
            "CodingCollabSignalsMemoryCeiling_dry_run_trace_Probe_063"
        ));
        return batch;
    }

    private static List<CodingCollabSignalsScenarioSpec> loadPhaseFourEntries() {
        List<CodingCollabSignalsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_064",
            "complexity_tradeoff_scaleout",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            93,
            5,
            1.15,
            96.0,
            "CodingCollabSignalsScaleOut_complexity_tradeoff_Probe_064"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_065",
            "hint_responsiveness_latencybudget",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            125,
            1,
            1.3,
            91.7,
            "CodingCollabSignalsLatencyBudget_hint_responsiveness_Probe_065"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_066",
            "clarifying_constraints_memoryceiling",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            163,
            2,
            1.45,
            87.0,
            "CodingCollabSignalsMemoryCeiling_clarifying_constraints_Probe_066"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_067",
            "edge_case_proactive_regressioncheck",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            205,
            3,
            1.6,
            81.1,
            "CodingCollabSignalsRegressionCheck_edge_case_proactive_Probe_067"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_068",
            "dry_run_trace_zerodowntime",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            190,
            4,
            1.75,
            72.4,
            "CodingCollabSignalsZeroDowntime_dry_run_trace_Probe_068"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_069",
            "complexity_tradeoff_staffreview",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            20,
            5,
            1.9,
            91.0,
            "CodingCollabSignalsStaffReview_complexity_tradeoff_Probe_069"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_070",
            "hint_responsiveness_edgeboundary",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            38,
            1,
            2.05,
            96.0,
            "CodingCollabSignalsEdgeBoundary_hint_responsiveness_Probe_070"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_071",
            "clarifying_constraints_faultrecovery",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            70,
            2,
            2.2,
            93.1,
            "CodingCollabSignalsFaultRecovery_clarifying_constraints_Probe_071"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_072",
            "edge_case_proactive_shardrebalance",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            108,
            3,
            1.0,
            88.4,
            "CodingCollabSignalsShardRebalance_edge_case_proactive_Probe_072"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_073",
            "dry_run_trace_lockcontention",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            150,
            4,
            1.15,
            82.5,
            "CodingCollabSignalsLockContention_dry_run_trace_Probe_073"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_074",
            "complexity_tradeoff_invariantaudit",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            220,
            5,
            1.3,
            73.8,
            "CodingCollabSignalsInvariantAudit_complexity_tradeoff_Probe_074"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_075",
            "hint_responsiveness_failoverdrill",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            50,
            1,
            1.45,
            92.4,
            "CodingCollabSignalsFailoverDrill_hint_responsiveness_Probe_075"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_076",
            "clarifying_constraints_productiontrace",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            68,
            2,
            1.6,
            89.4,
            "CodingCollabSignalsProductionTrace_clarifying_constraints_Probe_076"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_077",
            "edge_case_proactive_baseline",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            100,
            3,
            1.75,
            94.5,
            "CodingCollabSignalsBaseline_edge_case_proactive_Probe_077"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_078",
            "dry_run_trace_streamingload",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            138,
            4,
            1.9,
            89.8,
            "CodingCollabSignalsStreamingLoad_dry_run_trace_Probe_078"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_079",
            "complexity_tradeoff_scaleout",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            180,
            5,
            2.05,
            83.9,
            "CodingCollabSignalsScaleOut_complexity_tradeoff_Probe_079"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_080",
            "hint_responsiveness_latencybudget",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "StreamIngest_CodingCollabSignals",
            250,
            1,
            2.2,
            75.2,
            "CodingCollabSignalsLatencyBudget_hint_responsiveness_Probe_080"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_081",
            "clarifying_constraints_memoryceiling",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "FinTechLedger_CodingCollabSignals",
            80,
            2,
            1.0,
            93.8,
            "CodingCollabSignalsMemoryCeiling_clarifying_constraints_Probe_081"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_082",
            "edge_case_proactive_regressioncheck",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "EdgeSecurity_CodingCollabSignals",
            98,
            3,
            1.15,
            90.8,
            "CodingCollabSignalsRegressionCheck_edge_case_proactive_Probe_082"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_083",
            "dry_run_trace_zerodowntime",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "CorePlatform_CodingCollabSignals",
            130,
            4,
            1.3,
            86.1,
            "CodingCollabSignalsZeroDowntime_dry_run_trace_Probe_083"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_084",
            "complexity_tradeoff_staffreview",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "AutonomousML_CodingCollabSignals",
            168,
            5,
            1.45,
            91.2,
            "CodingCollabSignalsStaffReview_complexity_tradeoff_Probe_084"
        ));
        return batch;
    }

    private static List<CodingCollabSignalsScenarioSpec> loadPhaseFiveEntries() {
        List<CodingCollabSignalsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_085",
            "hint_responsiveness_regressioncheck",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            190,
            1,
            1.6,
            78.0,
            "CodingCollabSignalsRegressionCheck_hint_responsiveness_Probe_085"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_086",
            "clarifying_constraints_zerodowntime",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            20,
            2,
            1.75,
            96.0,
            "CodingCollabSignalsZeroDowntime_clarifying_constraints_Probe_086"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_087",
            "edge_case_proactive_staffreview",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            38,
            3,
            1.9,
            93.6,
            "CodingCollabSignalsStaffReview_edge_case_proactive_Probe_087"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_088",
            "dry_run_trace_edgeboundary",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            70,
            4,
            2.05,
            88.9,
            "CodingCollabSignalsEdgeBoundary_dry_run_trace_Probe_088"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_089",
            "complexity_tradeoff_faultrecovery",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            108,
            5,
            2.2,
            84.2,
            "CodingCollabSignalsFaultRecovery_complexity_tradeoff_Probe_089"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_090",
            "hint_responsiveness_shardrebalance",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            150,
            1,
            1.0,
            78.3,
            "CodingCollabSignalsShardRebalance_hint_responsiveness_Probe_090"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_091",
            "clarifying_constraints_lockcontention",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            220,
            2,
            1.15,
            79.4,
            "CodingCollabSignalsLockContention_clarifying_constraints_Probe_091"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_092",
            "edge_case_proactive_invariantaudit",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            50,
            3,
            1.3,
            96.0,
            "CodingCollabSignalsInvariantAudit_edge_case_proactive_Probe_092"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_093",
            "dry_run_trace_failoverdrill",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            68,
            4,
            1.45,
            95.0,
            "CodingCollabSignalsFailoverDrill_dry_run_trace_Probe_093"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_094",
            "complexity_tradeoff_productiontrace",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            100,
            5,
            1.6,
            90.3,
            "CodingCollabSignalsProductionTrace_complexity_tradeoff_Probe_094"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_095",
            "hint_responsiveness_baseline",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            138,
            1,
            1.75,
            85.6,
            "CodingCollabSignalsBaseline_hint_responsiveness_Probe_095"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_096",
            "clarifying_constraints_streamingload",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            180,
            2,
            1.9,
            79.7,
            "CodingCollabSignalsStreamingLoad_clarifying_constraints_Probe_096"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_097",
            "edge_case_proactive_scaleout",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            250,
            3,
            2.05,
            71.0,
            "CodingCollabSignalsScaleOut_edge_case_proactive_Probe_097"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_098",
            "dry_run_trace_latencybudget",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            80,
            4,
            2.2,
            96.0,
            "CodingCollabSignalsLatencyBudget_dry_run_trace_Probe_098"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_099",
            "complexity_tradeoff_memoryceiling",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            98,
            5,
            1.0,
            96.0,
            "CodingCollabSignalsMemoryCeiling_complexity_tradeoff_Probe_099"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_100",
            "hint_responsiveness_regressioncheck",
            "O_N_LINEAR_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            130,
            1,
            1.15,
            91.7,
            "CodingCollabSignalsRegressionCheck_hint_responsiveness_Probe_100"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_clarifying_constraints_101",
            "clarifying_constraints_zerodowntime",
            "O_N_LOG_N_CODINGCOLLABSIGNALS",
            "DevProductivity_CodingCollabSignals",
            168,
            2,
            1.3,
            87.0,
            "CodingCollabSignalsZeroDowntime_clarifying_constraints_Probe_101"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_edge_case_proactive_102",
            "edge_case_proactive_staffreview",
            "O_N_SQRT_N_CODINGCOLLABSIGNALS",
            "RealTimeAds_CodingCollabSignals",
            125,
            3,
            1.45,
            81.1,
            "CodingCollabSignalsStaffReview_edge_case_proactive_Probe_102"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_dry_run_trace_103",
            "dry_run_trace_edgeboundary",
            "O_N_2_QUAD_CODINGCOLLABSIGNALS",
            "DistributedKV_CodingCollabSignals",
            195,
            4,
            1.6,
            72.4,
            "CodingCollabSignalsEdgeBoundary_dry_run_trace_Probe_103"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_complexity_tradeoff_104",
            "complexity_tradeoff_faultrecovery",
            "O_1_CONST_CODINGCOLLABSIGNALS",
            "CloudInfra_CodingCollabSignals",
            25,
            5,
            1.75,
            91.0,
            "CodingCollabSignalsFaultRecovery_complexity_tradeoff_Probe_104"
        ));
        batch.add(new CodingCollabSignalsScenarioSpec(
            "coding_collab_signals_hint_responsiveness_105",
            "hint_responsiveness_shardrebalance",
            "O_LOG_N_CODINGCOLLABSIGNALS",
            "HyperScaleDB_CodingCollabSignals",
            43,
            1,
            1.9,
            96.0,
            "CodingCollabSignalsShardRebalance_hint_responsiveness_Probe_105"
        ));
        return batch;
    }

    public double computeCodingCollabSignalsClarifyingConstraintsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CodingCollabSignals.clarifying_constraints");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCodingCollabSignalsEdgeCaseProactiveMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CodingCollabSignals.edge_case_proactive");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCodingCollabSignalsDryRunTraceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CodingCollabSignals.dry_run_trace");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCodingCollabSignalsComplexityTradeoffMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CodingCollabSignals.complexity_tradeoff");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCodingCollabSignalsHintResponsivenessMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CodingCollabSignals.hint_responsiveness");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
