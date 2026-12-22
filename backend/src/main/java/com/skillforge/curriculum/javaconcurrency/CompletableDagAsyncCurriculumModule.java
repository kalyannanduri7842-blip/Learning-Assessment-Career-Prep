package com.skillforge.curriculum.javaconcurrency;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CompletableDagAsyncCurriculumModule {

    public record CompletableDagAsyncScenarioSpec(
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

    public record CompletableDagAsyncEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<CompletableDagAsyncScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, CompletableDagAsyncScenarioSpec> registryIndex = new LinkedHashMap<>();

    public CompletableDagAsyncCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<CompletableDagAsyncScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public CompletableDagAsyncEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<CompletableDagAsyncScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new CompletableDagAsyncEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<CompletableDagAsyncScenarioSpec> loadPhaseOneEntries() {
        List<CompletableDagAsyncScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_001",
            "then_compose_flat_edgeboundary",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            33,
            2,
            1.15,
            96.0,
            "CompletableDagAsyncEdgeBoundary_then_compose_flat_Probe_001"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_002",
            "allof_timeout_faultrecovery",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            65,
            3,
            1.3,
            91.7,
            "CompletableDagAsyncFaultRecovery_allof_timeout_Probe_002"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_003",
            "exceptionally_recover_shardrebalance",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            103,
            4,
            1.45,
            87.0,
            "CompletableDagAsyncShardRebalance_exceptionally_recover_Probe_003"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_004",
            "executor_starve_lockcontention",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            145,
            5,
            1.6,
            81.1,
            "CompletableDagAsyncLockContention_executor_starve_Probe_004"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_005",
            "backpressure_sem_invariantaudit",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            215,
            1,
            1.75,
            72.4,
            "CompletableDagAsyncInvariantAudit_backpressure_sem_Probe_005"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_006",
            "then_compose_flat_failoverdrill",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            45,
            2,
            1.9,
            91.0,
            "CompletableDagAsyncFailoverDrill_then_compose_flat_Probe_006"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_007",
            "allof_timeout_productiontrace",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            63,
            3,
            2.05,
            96.0,
            "CompletableDagAsyncProductionTrace_allof_timeout_Probe_007"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_008",
            "exceptionally_recover_baseline",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            95,
            4,
            2.2,
            93.1,
            "CompletableDagAsyncBaseline_exceptionally_recover_Probe_008"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_009",
            "executor_starve_streamingload",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            133,
            5,
            1.0,
            88.4,
            "CompletableDagAsyncStreamingLoad_executor_starve_Probe_009"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_010",
            "backpressure_sem_scaleout",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            175,
            1,
            1.15,
            82.5,
            "CompletableDagAsyncScaleOut_backpressure_sem_Probe_010"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_011",
            "then_compose_flat_latencybudget",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            245,
            2,
            1.3,
            73.8,
            "CompletableDagAsyncLatencyBudget_then_compose_flat_Probe_011"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_012",
            "allof_timeout_memoryceiling",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            75,
            3,
            1.45,
            92.4,
            "CompletableDagAsyncMemoryCeiling_allof_timeout_Probe_012"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_013",
            "exceptionally_recover_regressioncheck",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            93,
            4,
            1.6,
            89.4,
            "CompletableDagAsyncRegressionCheck_exceptionally_recover_Probe_013"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_014",
            "executor_starve_zerodowntime",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            125,
            5,
            1.75,
            94.5,
            "CompletableDagAsyncZeroDowntime_executor_starve_Probe_014"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_015",
            "backpressure_sem_staffreview",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            163,
            1,
            1.9,
            89.8,
            "CompletableDagAsyncStaffReview_backpressure_sem_Probe_015"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_016",
            "then_compose_flat_edgeboundary",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            205,
            2,
            2.05,
            83.9,
            "CompletableDagAsyncEdgeBoundary_then_compose_flat_Probe_016"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_017",
            "allof_timeout_faultrecovery",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            190,
            3,
            2.2,
            75.2,
            "CompletableDagAsyncFaultRecovery_allof_timeout_Probe_017"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_018",
            "exceptionally_recover_shardrebalance",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            20,
            4,
            1.0,
            93.8,
            "CompletableDagAsyncShardRebalance_exceptionally_recover_Probe_018"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_019",
            "executor_starve_lockcontention",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            38,
            5,
            1.15,
            90.8,
            "CompletableDagAsyncLockContention_executor_starve_Probe_019"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_020",
            "backpressure_sem_invariantaudit",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            70,
            1,
            1.3,
            86.1,
            "CompletableDagAsyncInvariantAudit_backpressure_sem_Probe_020"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_021",
            "then_compose_flat_failoverdrill",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            108,
            2,
            1.45,
            91.2,
            "CompletableDagAsyncFailoverDrill_then_compose_flat_Probe_021"
        ));
        return batch;
    }

    private static List<CompletableDagAsyncScenarioSpec> loadPhaseTwoEntries() {
        List<CompletableDagAsyncScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_022",
            "allof_timeout_lockcontention",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            215,
            3,
            1.6,
            78.0,
            "CompletableDagAsyncLockContention_allof_timeout_Probe_022"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_023",
            "exceptionally_recover_invariantaudit",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            45,
            4,
            1.75,
            96.0,
            "CompletableDagAsyncInvariantAudit_exceptionally_recover_Probe_023"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_024",
            "executor_starve_failoverdrill",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            63,
            5,
            1.9,
            93.6,
            "CompletableDagAsyncFailoverDrill_executor_starve_Probe_024"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_025",
            "backpressure_sem_productiontrace",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            95,
            1,
            2.05,
            88.9,
            "CompletableDagAsyncProductionTrace_backpressure_sem_Probe_025"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_026",
            "then_compose_flat_baseline",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            133,
            2,
            2.2,
            84.2,
            "CompletableDagAsyncBaseline_then_compose_flat_Probe_026"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_027",
            "allof_timeout_streamingload",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            175,
            3,
            1.0,
            78.3,
            "CompletableDagAsyncStreamingLoad_allof_timeout_Probe_027"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_028",
            "exceptionally_recover_scaleout",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            245,
            4,
            1.15,
            79.4,
            "CompletableDagAsyncScaleOut_exceptionally_recover_Probe_028"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_029",
            "executor_starve_latencybudget",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            75,
            5,
            1.3,
            96.0,
            "CompletableDagAsyncLatencyBudget_executor_starve_Probe_029"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_030",
            "backpressure_sem_memoryceiling",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            93,
            1,
            1.45,
            95.0,
            "CompletableDagAsyncMemoryCeiling_backpressure_sem_Probe_030"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_031",
            "then_compose_flat_regressioncheck",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            125,
            2,
            1.6,
            90.3,
            "CompletableDagAsyncRegressionCheck_then_compose_flat_Probe_031"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_032",
            "allof_timeout_zerodowntime",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            163,
            3,
            1.75,
            85.6,
            "CompletableDagAsyncZeroDowntime_allof_timeout_Probe_032"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_033",
            "exceptionally_recover_staffreview",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            205,
            4,
            1.9,
            79.7,
            "CompletableDagAsyncStaffReview_exceptionally_recover_Probe_033"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_034",
            "executor_starve_edgeboundary",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            190,
            5,
            2.05,
            71.0,
            "CompletableDagAsyncEdgeBoundary_executor_starve_Probe_034"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_035",
            "backpressure_sem_faultrecovery",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            20,
            1,
            2.2,
            96.0,
            "CompletableDagAsyncFaultRecovery_backpressure_sem_Probe_035"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_036",
            "then_compose_flat_shardrebalance",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            38,
            2,
            1.0,
            96.0,
            "CompletableDagAsyncShardRebalance_then_compose_flat_Probe_036"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_037",
            "allof_timeout_lockcontention",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            70,
            3,
            1.15,
            91.7,
            "CompletableDagAsyncLockContention_allof_timeout_Probe_037"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_038",
            "exceptionally_recover_invariantaudit",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            108,
            4,
            1.3,
            87.0,
            "CompletableDagAsyncInvariantAudit_exceptionally_recover_Probe_038"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_039",
            "executor_starve_failoverdrill",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            150,
            5,
            1.45,
            81.1,
            "CompletableDagAsyncFailoverDrill_executor_starve_Probe_039"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_040",
            "backpressure_sem_productiontrace",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            220,
            1,
            1.6,
            72.4,
            "CompletableDagAsyncProductionTrace_backpressure_sem_Probe_040"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_041",
            "then_compose_flat_baseline",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            50,
            2,
            1.75,
            91.0,
            "CompletableDagAsyncBaseline_then_compose_flat_Probe_041"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_042",
            "allof_timeout_streamingload",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            68,
            3,
            1.9,
            96.0,
            "CompletableDagAsyncStreamingLoad_allof_timeout_Probe_042"
        ));
        return batch;
    }

    private static List<CompletableDagAsyncScenarioSpec> loadPhaseThreeEntries() {
        List<CompletableDagAsyncScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_043",
            "exceptionally_recover_productiontrace",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            133,
            4,
            2.05,
            89.8,
            "CompletableDagAsyncProductionTrace_exceptionally_recover_Probe_043"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_044",
            "executor_starve_baseline",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            175,
            5,
            2.2,
            83.9,
            "CompletableDagAsyncBaseline_executor_starve_Probe_044"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_045",
            "backpressure_sem_streamingload",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            245,
            1,
            1.0,
            75.2,
            "CompletableDagAsyncStreamingLoad_backpressure_sem_Probe_045"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_046",
            "then_compose_flat_scaleout",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            75,
            2,
            1.15,
            93.8,
            "CompletableDagAsyncScaleOut_then_compose_flat_Probe_046"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_047",
            "allof_timeout_latencybudget",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            93,
            3,
            1.3,
            90.8,
            "CompletableDagAsyncLatencyBudget_allof_timeout_Probe_047"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_048",
            "exceptionally_recover_memoryceiling",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            125,
            4,
            1.45,
            86.1,
            "CompletableDagAsyncMemoryCeiling_exceptionally_recover_Probe_048"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_049",
            "executor_starve_regressioncheck",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            163,
            5,
            1.6,
            91.2,
            "CompletableDagAsyncRegressionCheck_executor_starve_Probe_049"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_050",
            "backpressure_sem_zerodowntime",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            205,
            1,
            1.75,
            85.3,
            "CompletableDagAsyncZeroDowntime_backpressure_sem_Probe_050"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_051",
            "then_compose_flat_staffreview",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            190,
            2,
            1.9,
            76.6,
            "CompletableDagAsyncStaffReview_then_compose_flat_Probe_051"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_052",
            "allof_timeout_edgeboundary",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            20,
            3,
            2.05,
            95.2,
            "CompletableDagAsyncEdgeBoundary_allof_timeout_Probe_052"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_053",
            "exceptionally_recover_faultrecovery",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            38,
            4,
            2.2,
            92.2,
            "CompletableDagAsyncFaultRecovery_exceptionally_recover_Probe_053"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_054",
            "executor_starve_shardrebalance",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            70,
            5,
            1.0,
            87.5,
            "CompletableDagAsyncShardRebalance_executor_starve_Probe_054"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_055",
            "backpressure_sem_lockcontention",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            108,
            1,
            1.15,
            82.8,
            "CompletableDagAsyncLockContention_backpressure_sem_Probe_055"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_056",
            "then_compose_flat_invariantaudit",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            150,
            2,
            1.3,
            86.7,
            "CompletableDagAsyncInvariantAudit_then_compose_flat_Probe_056"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_057",
            "allof_timeout_failoverdrill",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            220,
            3,
            1.45,
            78.0,
            "CompletableDagAsyncFailoverDrill_allof_timeout_Probe_057"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_058",
            "exceptionally_recover_productiontrace",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            50,
            4,
            1.6,
            96.0,
            "CompletableDagAsyncProductionTrace_exceptionally_recover_Probe_058"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_059",
            "executor_starve_baseline",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            68,
            5,
            1.75,
            93.6,
            "CompletableDagAsyncBaseline_executor_starve_Probe_059"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_060",
            "backpressure_sem_streamingload",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            100,
            1,
            1.9,
            88.9,
            "CompletableDagAsyncStreamingLoad_backpressure_sem_Probe_060"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_061",
            "then_compose_flat_scaleout",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            138,
            2,
            2.05,
            84.2,
            "CompletableDagAsyncScaleOut_then_compose_flat_Probe_061"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_062",
            "allof_timeout_latencybudget",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            180,
            3,
            2.2,
            78.3,
            "CompletableDagAsyncLatencyBudget_allof_timeout_Probe_062"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_063",
            "exceptionally_recover_memoryceiling",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            250,
            4,
            1.0,
            79.4,
            "CompletableDagAsyncMemoryCeiling_exceptionally_recover_Probe_063"
        ));
        return batch;
    }

    private static List<CompletableDagAsyncScenarioSpec> loadPhaseFourEntries() {
        List<CompletableDagAsyncScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_064",
            "executor_starve_scaleout",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            93,
            5,
            1.15,
            96.0,
            "CompletableDagAsyncScaleOut_executor_starve_Probe_064"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_065",
            "backpressure_sem_latencybudget",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            125,
            1,
            1.3,
            91.7,
            "CompletableDagAsyncLatencyBudget_backpressure_sem_Probe_065"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_066",
            "then_compose_flat_memoryceiling",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            163,
            2,
            1.45,
            87.0,
            "CompletableDagAsyncMemoryCeiling_then_compose_flat_Probe_066"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_067",
            "allof_timeout_regressioncheck",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            205,
            3,
            1.6,
            81.1,
            "CompletableDagAsyncRegressionCheck_allof_timeout_Probe_067"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_068",
            "exceptionally_recover_zerodowntime",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            190,
            4,
            1.75,
            72.4,
            "CompletableDagAsyncZeroDowntime_exceptionally_recover_Probe_068"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_069",
            "executor_starve_staffreview",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            20,
            5,
            1.9,
            91.0,
            "CompletableDagAsyncStaffReview_executor_starve_Probe_069"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_070",
            "backpressure_sem_edgeboundary",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            38,
            1,
            2.05,
            96.0,
            "CompletableDagAsyncEdgeBoundary_backpressure_sem_Probe_070"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_071",
            "then_compose_flat_faultrecovery",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            70,
            2,
            2.2,
            93.1,
            "CompletableDagAsyncFaultRecovery_then_compose_flat_Probe_071"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_072",
            "allof_timeout_shardrebalance",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            108,
            3,
            1.0,
            88.4,
            "CompletableDagAsyncShardRebalance_allof_timeout_Probe_072"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_073",
            "exceptionally_recover_lockcontention",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            150,
            4,
            1.15,
            82.5,
            "CompletableDagAsyncLockContention_exceptionally_recover_Probe_073"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_074",
            "executor_starve_invariantaudit",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            220,
            5,
            1.3,
            73.8,
            "CompletableDagAsyncInvariantAudit_executor_starve_Probe_074"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_075",
            "backpressure_sem_failoverdrill",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            50,
            1,
            1.45,
            92.4,
            "CompletableDagAsyncFailoverDrill_backpressure_sem_Probe_075"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_076",
            "then_compose_flat_productiontrace",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            68,
            2,
            1.6,
            89.4,
            "CompletableDagAsyncProductionTrace_then_compose_flat_Probe_076"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_077",
            "allof_timeout_baseline",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            100,
            3,
            1.75,
            94.5,
            "CompletableDagAsyncBaseline_allof_timeout_Probe_077"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_078",
            "exceptionally_recover_streamingload",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            138,
            4,
            1.9,
            89.8,
            "CompletableDagAsyncStreamingLoad_exceptionally_recover_Probe_078"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_079",
            "executor_starve_scaleout",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            180,
            5,
            2.05,
            83.9,
            "CompletableDagAsyncScaleOut_executor_starve_Probe_079"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_080",
            "backpressure_sem_latencybudget",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "StreamIngest_CompletableDagAsync",
            250,
            1,
            2.2,
            75.2,
            "CompletableDagAsyncLatencyBudget_backpressure_sem_Probe_080"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_081",
            "then_compose_flat_memoryceiling",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "FinTechLedger_CompletableDagAsync",
            80,
            2,
            1.0,
            93.8,
            "CompletableDagAsyncMemoryCeiling_then_compose_flat_Probe_081"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_082",
            "allof_timeout_regressioncheck",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "EdgeSecurity_CompletableDagAsync",
            98,
            3,
            1.15,
            90.8,
            "CompletableDagAsyncRegressionCheck_allof_timeout_Probe_082"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_083",
            "exceptionally_recover_zerodowntime",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "CorePlatform_CompletableDagAsync",
            130,
            4,
            1.3,
            86.1,
            "CompletableDagAsyncZeroDowntime_exceptionally_recover_Probe_083"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_084",
            "executor_starve_staffreview",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "AutonomousML_CompletableDagAsync",
            168,
            5,
            1.45,
            91.2,
            "CompletableDagAsyncStaffReview_executor_starve_Probe_084"
        ));
        return batch;
    }

    private static List<CompletableDagAsyncScenarioSpec> loadPhaseFiveEntries() {
        List<CompletableDagAsyncScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_085",
            "backpressure_sem_regressioncheck",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            190,
            1,
            1.6,
            78.0,
            "CompletableDagAsyncRegressionCheck_backpressure_sem_Probe_085"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_086",
            "then_compose_flat_zerodowntime",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            20,
            2,
            1.75,
            96.0,
            "CompletableDagAsyncZeroDowntime_then_compose_flat_Probe_086"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_087",
            "allof_timeout_staffreview",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            38,
            3,
            1.9,
            93.6,
            "CompletableDagAsyncStaffReview_allof_timeout_Probe_087"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_088",
            "exceptionally_recover_edgeboundary",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            70,
            4,
            2.05,
            88.9,
            "CompletableDagAsyncEdgeBoundary_exceptionally_recover_Probe_088"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_089",
            "executor_starve_faultrecovery",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            108,
            5,
            2.2,
            84.2,
            "CompletableDagAsyncFaultRecovery_executor_starve_Probe_089"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_090",
            "backpressure_sem_shardrebalance",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            150,
            1,
            1.0,
            78.3,
            "CompletableDagAsyncShardRebalance_backpressure_sem_Probe_090"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_091",
            "then_compose_flat_lockcontention",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            220,
            2,
            1.15,
            79.4,
            "CompletableDagAsyncLockContention_then_compose_flat_Probe_091"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_092",
            "allof_timeout_invariantaudit",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            50,
            3,
            1.3,
            96.0,
            "CompletableDagAsyncInvariantAudit_allof_timeout_Probe_092"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_093",
            "exceptionally_recover_failoverdrill",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            68,
            4,
            1.45,
            95.0,
            "CompletableDagAsyncFailoverDrill_exceptionally_recover_Probe_093"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_094",
            "executor_starve_productiontrace",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            100,
            5,
            1.6,
            90.3,
            "CompletableDagAsyncProductionTrace_executor_starve_Probe_094"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_095",
            "backpressure_sem_baseline",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            138,
            1,
            1.75,
            85.6,
            "CompletableDagAsyncBaseline_backpressure_sem_Probe_095"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_096",
            "then_compose_flat_streamingload",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            180,
            2,
            1.9,
            79.7,
            "CompletableDagAsyncStreamingLoad_then_compose_flat_Probe_096"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_097",
            "allof_timeout_scaleout",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            250,
            3,
            2.05,
            71.0,
            "CompletableDagAsyncScaleOut_allof_timeout_Probe_097"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_098",
            "exceptionally_recover_latencybudget",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            80,
            4,
            2.2,
            96.0,
            "CompletableDagAsyncLatencyBudget_exceptionally_recover_Probe_098"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_099",
            "executor_starve_memoryceiling",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            98,
            5,
            1.0,
            96.0,
            "CompletableDagAsyncMemoryCeiling_executor_starve_Probe_099"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_100",
            "backpressure_sem_regressioncheck",
            "O_N_LINEAR_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            130,
            1,
            1.15,
            91.7,
            "CompletableDagAsyncRegressionCheck_backpressure_sem_Probe_100"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_then_compose_flat_101",
            "then_compose_flat_zerodowntime",
            "O_N_LOG_N_COMPLETABLEDAGASYNC",
            "DevProductivity_CompletableDagAsync",
            168,
            2,
            1.3,
            87.0,
            "CompletableDagAsyncZeroDowntime_then_compose_flat_Probe_101"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_allof_timeout_102",
            "allof_timeout_staffreview",
            "O_N_SQRT_N_COMPLETABLEDAGASYNC",
            "RealTimeAds_CompletableDagAsync",
            125,
            3,
            1.45,
            81.1,
            "CompletableDagAsyncStaffReview_allof_timeout_Probe_102"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_exceptionally_recover_103",
            "exceptionally_recover_edgeboundary",
            "O_N_2_QUAD_COMPLETABLEDAGASYNC",
            "DistributedKV_CompletableDagAsync",
            195,
            4,
            1.6,
            72.4,
            "CompletableDagAsyncEdgeBoundary_exceptionally_recover_Probe_103"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_executor_starve_104",
            "executor_starve_faultrecovery",
            "O_1_CONST_COMPLETABLEDAGASYNC",
            "CloudInfra_CompletableDagAsync",
            25,
            5,
            1.75,
            91.0,
            "CompletableDagAsyncFaultRecovery_executor_starve_Probe_104"
        ));
        batch.add(new CompletableDagAsyncScenarioSpec(
            "completable_dag_async_backpressure_sem_105",
            "backpressure_sem_shardrebalance",
            "O_LOG_N_COMPLETABLEDAGASYNC",
            "HyperScaleDB_CompletableDagAsync",
            43,
            1,
            1.9,
            96.0,
            "CompletableDagAsyncShardRebalance_backpressure_sem_Probe_105"
        ));
        return batch;
    }

    public double computeCompletableDagAsyncThenComposeFlatMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompletableDagAsync.then_compose_flat");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompletableDagAsyncAllofTimeoutMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompletableDagAsync.allof_timeout");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompletableDagAsyncExceptionallyRecoverMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompletableDagAsync.exceptionally_recover");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompletableDagAsyncExecutorStarveMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompletableDagAsync.executor_starve");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompletableDagAsyncBackpressureSemMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompletableDagAsync.backpressure_sem");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
