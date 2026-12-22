package com.skillforge.curriculum.graphalgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KahnTopologicalDagCurriculumModule {

    public record KahnTopologicalDagScenarioSpec(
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

    public record KahnTopologicalDagEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<KahnTopologicalDagScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, KahnTopologicalDagScenarioSpec> registryIndex = new LinkedHashMap<>();

    public KahnTopologicalDagCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<KahnTopologicalDagScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public KahnTopologicalDagEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<KahnTopologicalDagScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new KahnTopologicalDagEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<KahnTopologicalDagScenarioSpec> loadPhaseOneEntries() {
        List<KahnTopologicalDagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_001",
            "indegree_zero_edgeboundary",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            33,
            2,
            1.15,
            96.0,
            "KahnTopologicalDagEdgeBoundary_indegree_zero_Probe_001"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_002",
            "cycle_guard_faultrecovery",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            65,
            3,
            1.3,
            91.7,
            "KahnTopologicalDagFaultRecovery_cycle_guard_Probe_002"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_003",
            "dag_longest_shardrebalance",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            103,
            4,
            1.45,
            87.0,
            "KahnTopologicalDagShardRebalance_dag_longest_Probe_003"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_004",
            "course_prereq_lockcontention",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            145,
            5,
            1.6,
            81.1,
            "KahnTopologicalDagLockContention_course_prereq_Probe_004"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_005",
            "parallel_stage_invariantaudit",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            215,
            1,
            1.75,
            72.4,
            "KahnTopologicalDagInvariantAudit_parallel_stage_Probe_005"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_006",
            "indegree_zero_failoverdrill",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            45,
            2,
            1.9,
            91.0,
            "KahnTopologicalDagFailoverDrill_indegree_zero_Probe_006"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_007",
            "cycle_guard_productiontrace",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            63,
            3,
            2.05,
            96.0,
            "KahnTopologicalDagProductionTrace_cycle_guard_Probe_007"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_008",
            "dag_longest_baseline",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            95,
            4,
            2.2,
            93.1,
            "KahnTopologicalDagBaseline_dag_longest_Probe_008"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_009",
            "course_prereq_streamingload",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            133,
            5,
            1.0,
            88.4,
            "KahnTopologicalDagStreamingLoad_course_prereq_Probe_009"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_010",
            "parallel_stage_scaleout",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            175,
            1,
            1.15,
            82.5,
            "KahnTopologicalDagScaleOut_parallel_stage_Probe_010"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_011",
            "indegree_zero_latencybudget",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            245,
            2,
            1.3,
            73.8,
            "KahnTopologicalDagLatencyBudget_indegree_zero_Probe_011"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_012",
            "cycle_guard_memoryceiling",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            75,
            3,
            1.45,
            92.4,
            "KahnTopologicalDagMemoryCeiling_cycle_guard_Probe_012"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_013",
            "dag_longest_regressioncheck",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            93,
            4,
            1.6,
            89.4,
            "KahnTopologicalDagRegressionCheck_dag_longest_Probe_013"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_014",
            "course_prereq_zerodowntime",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            125,
            5,
            1.75,
            94.5,
            "KahnTopologicalDagZeroDowntime_course_prereq_Probe_014"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_015",
            "parallel_stage_staffreview",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            163,
            1,
            1.9,
            89.8,
            "KahnTopologicalDagStaffReview_parallel_stage_Probe_015"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_016",
            "indegree_zero_edgeboundary",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            205,
            2,
            2.05,
            83.9,
            "KahnTopologicalDagEdgeBoundary_indegree_zero_Probe_016"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_017",
            "cycle_guard_faultrecovery",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            190,
            3,
            2.2,
            75.2,
            "KahnTopologicalDagFaultRecovery_cycle_guard_Probe_017"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_018",
            "dag_longest_shardrebalance",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            20,
            4,
            1.0,
            93.8,
            "KahnTopologicalDagShardRebalance_dag_longest_Probe_018"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_019",
            "course_prereq_lockcontention",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            38,
            5,
            1.15,
            90.8,
            "KahnTopologicalDagLockContention_course_prereq_Probe_019"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_020",
            "parallel_stage_invariantaudit",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            70,
            1,
            1.3,
            86.1,
            "KahnTopologicalDagInvariantAudit_parallel_stage_Probe_020"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_021",
            "indegree_zero_failoverdrill",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            108,
            2,
            1.45,
            91.2,
            "KahnTopologicalDagFailoverDrill_indegree_zero_Probe_021"
        ));
        return batch;
    }

    private static List<KahnTopologicalDagScenarioSpec> loadPhaseTwoEntries() {
        List<KahnTopologicalDagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_022",
            "cycle_guard_lockcontention",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            215,
            3,
            1.6,
            78.0,
            "KahnTopologicalDagLockContention_cycle_guard_Probe_022"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_023",
            "dag_longest_invariantaudit",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            45,
            4,
            1.75,
            96.0,
            "KahnTopologicalDagInvariantAudit_dag_longest_Probe_023"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_024",
            "course_prereq_failoverdrill",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            63,
            5,
            1.9,
            93.6,
            "KahnTopologicalDagFailoverDrill_course_prereq_Probe_024"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_025",
            "parallel_stage_productiontrace",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            95,
            1,
            2.05,
            88.9,
            "KahnTopologicalDagProductionTrace_parallel_stage_Probe_025"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_026",
            "indegree_zero_baseline",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            133,
            2,
            2.2,
            84.2,
            "KahnTopologicalDagBaseline_indegree_zero_Probe_026"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_027",
            "cycle_guard_streamingload",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            175,
            3,
            1.0,
            78.3,
            "KahnTopologicalDagStreamingLoad_cycle_guard_Probe_027"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_028",
            "dag_longest_scaleout",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            245,
            4,
            1.15,
            79.4,
            "KahnTopologicalDagScaleOut_dag_longest_Probe_028"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_029",
            "course_prereq_latencybudget",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            75,
            5,
            1.3,
            96.0,
            "KahnTopologicalDagLatencyBudget_course_prereq_Probe_029"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_030",
            "parallel_stage_memoryceiling",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            93,
            1,
            1.45,
            95.0,
            "KahnTopologicalDagMemoryCeiling_parallel_stage_Probe_030"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_031",
            "indegree_zero_regressioncheck",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            125,
            2,
            1.6,
            90.3,
            "KahnTopologicalDagRegressionCheck_indegree_zero_Probe_031"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_032",
            "cycle_guard_zerodowntime",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            163,
            3,
            1.75,
            85.6,
            "KahnTopologicalDagZeroDowntime_cycle_guard_Probe_032"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_033",
            "dag_longest_staffreview",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            205,
            4,
            1.9,
            79.7,
            "KahnTopologicalDagStaffReview_dag_longest_Probe_033"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_034",
            "course_prereq_edgeboundary",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            190,
            5,
            2.05,
            71.0,
            "KahnTopologicalDagEdgeBoundary_course_prereq_Probe_034"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_035",
            "parallel_stage_faultrecovery",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            20,
            1,
            2.2,
            96.0,
            "KahnTopologicalDagFaultRecovery_parallel_stage_Probe_035"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_036",
            "indegree_zero_shardrebalance",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            38,
            2,
            1.0,
            96.0,
            "KahnTopologicalDagShardRebalance_indegree_zero_Probe_036"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_037",
            "cycle_guard_lockcontention",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            70,
            3,
            1.15,
            91.7,
            "KahnTopologicalDagLockContention_cycle_guard_Probe_037"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_038",
            "dag_longest_invariantaudit",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            108,
            4,
            1.3,
            87.0,
            "KahnTopologicalDagInvariantAudit_dag_longest_Probe_038"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_039",
            "course_prereq_failoverdrill",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            150,
            5,
            1.45,
            81.1,
            "KahnTopologicalDagFailoverDrill_course_prereq_Probe_039"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_040",
            "parallel_stage_productiontrace",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            220,
            1,
            1.6,
            72.4,
            "KahnTopologicalDagProductionTrace_parallel_stage_Probe_040"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_041",
            "indegree_zero_baseline",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            50,
            2,
            1.75,
            91.0,
            "KahnTopologicalDagBaseline_indegree_zero_Probe_041"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_042",
            "cycle_guard_streamingload",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            68,
            3,
            1.9,
            96.0,
            "KahnTopologicalDagStreamingLoad_cycle_guard_Probe_042"
        ));
        return batch;
    }

    private static List<KahnTopologicalDagScenarioSpec> loadPhaseThreeEntries() {
        List<KahnTopologicalDagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_043",
            "dag_longest_productiontrace",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            133,
            4,
            2.05,
            89.8,
            "KahnTopologicalDagProductionTrace_dag_longest_Probe_043"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_044",
            "course_prereq_baseline",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            175,
            5,
            2.2,
            83.9,
            "KahnTopologicalDagBaseline_course_prereq_Probe_044"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_045",
            "parallel_stage_streamingload",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            245,
            1,
            1.0,
            75.2,
            "KahnTopologicalDagStreamingLoad_parallel_stage_Probe_045"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_046",
            "indegree_zero_scaleout",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            75,
            2,
            1.15,
            93.8,
            "KahnTopologicalDagScaleOut_indegree_zero_Probe_046"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_047",
            "cycle_guard_latencybudget",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            93,
            3,
            1.3,
            90.8,
            "KahnTopologicalDagLatencyBudget_cycle_guard_Probe_047"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_048",
            "dag_longest_memoryceiling",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            125,
            4,
            1.45,
            86.1,
            "KahnTopologicalDagMemoryCeiling_dag_longest_Probe_048"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_049",
            "course_prereq_regressioncheck",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            163,
            5,
            1.6,
            91.2,
            "KahnTopologicalDagRegressionCheck_course_prereq_Probe_049"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_050",
            "parallel_stage_zerodowntime",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            205,
            1,
            1.75,
            85.3,
            "KahnTopologicalDagZeroDowntime_parallel_stage_Probe_050"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_051",
            "indegree_zero_staffreview",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            190,
            2,
            1.9,
            76.6,
            "KahnTopologicalDagStaffReview_indegree_zero_Probe_051"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_052",
            "cycle_guard_edgeboundary",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            20,
            3,
            2.05,
            95.2,
            "KahnTopologicalDagEdgeBoundary_cycle_guard_Probe_052"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_053",
            "dag_longest_faultrecovery",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            38,
            4,
            2.2,
            92.2,
            "KahnTopologicalDagFaultRecovery_dag_longest_Probe_053"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_054",
            "course_prereq_shardrebalance",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            70,
            5,
            1.0,
            87.5,
            "KahnTopologicalDagShardRebalance_course_prereq_Probe_054"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_055",
            "parallel_stage_lockcontention",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            108,
            1,
            1.15,
            82.8,
            "KahnTopologicalDagLockContention_parallel_stage_Probe_055"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_056",
            "indegree_zero_invariantaudit",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            150,
            2,
            1.3,
            86.7,
            "KahnTopologicalDagInvariantAudit_indegree_zero_Probe_056"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_057",
            "cycle_guard_failoverdrill",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            220,
            3,
            1.45,
            78.0,
            "KahnTopologicalDagFailoverDrill_cycle_guard_Probe_057"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_058",
            "dag_longest_productiontrace",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            50,
            4,
            1.6,
            96.0,
            "KahnTopologicalDagProductionTrace_dag_longest_Probe_058"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_059",
            "course_prereq_baseline",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            68,
            5,
            1.75,
            93.6,
            "KahnTopologicalDagBaseline_course_prereq_Probe_059"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_060",
            "parallel_stage_streamingload",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            100,
            1,
            1.9,
            88.9,
            "KahnTopologicalDagStreamingLoad_parallel_stage_Probe_060"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_061",
            "indegree_zero_scaleout",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            138,
            2,
            2.05,
            84.2,
            "KahnTopologicalDagScaleOut_indegree_zero_Probe_061"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_062",
            "cycle_guard_latencybudget",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            180,
            3,
            2.2,
            78.3,
            "KahnTopologicalDagLatencyBudget_cycle_guard_Probe_062"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_063",
            "dag_longest_memoryceiling",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            250,
            4,
            1.0,
            79.4,
            "KahnTopologicalDagMemoryCeiling_dag_longest_Probe_063"
        ));
        return batch;
    }

    private static List<KahnTopologicalDagScenarioSpec> loadPhaseFourEntries() {
        List<KahnTopologicalDagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_064",
            "course_prereq_scaleout",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            93,
            5,
            1.15,
            96.0,
            "KahnTopologicalDagScaleOut_course_prereq_Probe_064"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_065",
            "parallel_stage_latencybudget",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            125,
            1,
            1.3,
            91.7,
            "KahnTopologicalDagLatencyBudget_parallel_stage_Probe_065"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_066",
            "indegree_zero_memoryceiling",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            163,
            2,
            1.45,
            87.0,
            "KahnTopologicalDagMemoryCeiling_indegree_zero_Probe_066"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_067",
            "cycle_guard_regressioncheck",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            205,
            3,
            1.6,
            81.1,
            "KahnTopologicalDagRegressionCheck_cycle_guard_Probe_067"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_068",
            "dag_longest_zerodowntime",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            190,
            4,
            1.75,
            72.4,
            "KahnTopologicalDagZeroDowntime_dag_longest_Probe_068"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_069",
            "course_prereq_staffreview",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            20,
            5,
            1.9,
            91.0,
            "KahnTopologicalDagStaffReview_course_prereq_Probe_069"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_070",
            "parallel_stage_edgeboundary",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            38,
            1,
            2.05,
            96.0,
            "KahnTopologicalDagEdgeBoundary_parallel_stage_Probe_070"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_071",
            "indegree_zero_faultrecovery",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            70,
            2,
            2.2,
            93.1,
            "KahnTopologicalDagFaultRecovery_indegree_zero_Probe_071"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_072",
            "cycle_guard_shardrebalance",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            108,
            3,
            1.0,
            88.4,
            "KahnTopologicalDagShardRebalance_cycle_guard_Probe_072"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_073",
            "dag_longest_lockcontention",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            150,
            4,
            1.15,
            82.5,
            "KahnTopologicalDagLockContention_dag_longest_Probe_073"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_074",
            "course_prereq_invariantaudit",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            220,
            5,
            1.3,
            73.8,
            "KahnTopologicalDagInvariantAudit_course_prereq_Probe_074"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_075",
            "parallel_stage_failoverdrill",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            50,
            1,
            1.45,
            92.4,
            "KahnTopologicalDagFailoverDrill_parallel_stage_Probe_075"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_076",
            "indegree_zero_productiontrace",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            68,
            2,
            1.6,
            89.4,
            "KahnTopologicalDagProductionTrace_indegree_zero_Probe_076"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_077",
            "cycle_guard_baseline",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            100,
            3,
            1.75,
            94.5,
            "KahnTopologicalDagBaseline_cycle_guard_Probe_077"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_078",
            "dag_longest_streamingload",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            138,
            4,
            1.9,
            89.8,
            "KahnTopologicalDagStreamingLoad_dag_longest_Probe_078"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_079",
            "course_prereq_scaleout",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            180,
            5,
            2.05,
            83.9,
            "KahnTopologicalDagScaleOut_course_prereq_Probe_079"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_080",
            "parallel_stage_latencybudget",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "StreamIngest_KahnTopologicalDag",
            250,
            1,
            2.2,
            75.2,
            "KahnTopologicalDagLatencyBudget_parallel_stage_Probe_080"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_081",
            "indegree_zero_memoryceiling",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "FinTechLedger_KahnTopologicalDag",
            80,
            2,
            1.0,
            93.8,
            "KahnTopologicalDagMemoryCeiling_indegree_zero_Probe_081"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_082",
            "cycle_guard_regressioncheck",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "EdgeSecurity_KahnTopologicalDag",
            98,
            3,
            1.15,
            90.8,
            "KahnTopologicalDagRegressionCheck_cycle_guard_Probe_082"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_083",
            "dag_longest_zerodowntime",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "CorePlatform_KahnTopologicalDag",
            130,
            4,
            1.3,
            86.1,
            "KahnTopologicalDagZeroDowntime_dag_longest_Probe_083"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_084",
            "course_prereq_staffreview",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "AutonomousML_KahnTopologicalDag",
            168,
            5,
            1.45,
            91.2,
            "KahnTopologicalDagStaffReview_course_prereq_Probe_084"
        ));
        return batch;
    }

    private static List<KahnTopologicalDagScenarioSpec> loadPhaseFiveEntries() {
        List<KahnTopologicalDagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_085",
            "parallel_stage_regressioncheck",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            190,
            1,
            1.6,
            78.0,
            "KahnTopologicalDagRegressionCheck_parallel_stage_Probe_085"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_086",
            "indegree_zero_zerodowntime",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            20,
            2,
            1.75,
            96.0,
            "KahnTopologicalDagZeroDowntime_indegree_zero_Probe_086"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_087",
            "cycle_guard_staffreview",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            38,
            3,
            1.9,
            93.6,
            "KahnTopologicalDagStaffReview_cycle_guard_Probe_087"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_088",
            "dag_longest_edgeboundary",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            70,
            4,
            2.05,
            88.9,
            "KahnTopologicalDagEdgeBoundary_dag_longest_Probe_088"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_089",
            "course_prereq_faultrecovery",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            108,
            5,
            2.2,
            84.2,
            "KahnTopologicalDagFaultRecovery_course_prereq_Probe_089"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_090",
            "parallel_stage_shardrebalance",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            150,
            1,
            1.0,
            78.3,
            "KahnTopologicalDagShardRebalance_parallel_stage_Probe_090"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_091",
            "indegree_zero_lockcontention",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            220,
            2,
            1.15,
            79.4,
            "KahnTopologicalDagLockContention_indegree_zero_Probe_091"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_092",
            "cycle_guard_invariantaudit",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            50,
            3,
            1.3,
            96.0,
            "KahnTopologicalDagInvariantAudit_cycle_guard_Probe_092"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_093",
            "dag_longest_failoverdrill",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            68,
            4,
            1.45,
            95.0,
            "KahnTopologicalDagFailoverDrill_dag_longest_Probe_093"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_094",
            "course_prereq_productiontrace",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            100,
            5,
            1.6,
            90.3,
            "KahnTopologicalDagProductionTrace_course_prereq_Probe_094"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_095",
            "parallel_stage_baseline",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            138,
            1,
            1.75,
            85.6,
            "KahnTopologicalDagBaseline_parallel_stage_Probe_095"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_096",
            "indegree_zero_streamingload",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            180,
            2,
            1.9,
            79.7,
            "KahnTopologicalDagStreamingLoad_indegree_zero_Probe_096"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_097",
            "cycle_guard_scaleout",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            250,
            3,
            2.05,
            71.0,
            "KahnTopologicalDagScaleOut_cycle_guard_Probe_097"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_098",
            "dag_longest_latencybudget",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            80,
            4,
            2.2,
            96.0,
            "KahnTopologicalDagLatencyBudget_dag_longest_Probe_098"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_099",
            "course_prereq_memoryceiling",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            98,
            5,
            1.0,
            96.0,
            "KahnTopologicalDagMemoryCeiling_course_prereq_Probe_099"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_100",
            "parallel_stage_regressioncheck",
            "O_N_LINEAR_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            130,
            1,
            1.15,
            91.7,
            "KahnTopologicalDagRegressionCheck_parallel_stage_Probe_100"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_indegree_zero_101",
            "indegree_zero_zerodowntime",
            "O_N_LOG_N_KAHNTOPOLOGICALDAG",
            "DevProductivity_KahnTopologicalDag",
            168,
            2,
            1.3,
            87.0,
            "KahnTopologicalDagZeroDowntime_indegree_zero_Probe_101"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_cycle_guard_102",
            "cycle_guard_staffreview",
            "O_N_SQRT_N_KAHNTOPOLOGICALDAG",
            "RealTimeAds_KahnTopologicalDag",
            125,
            3,
            1.45,
            81.1,
            "KahnTopologicalDagStaffReview_cycle_guard_Probe_102"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_dag_longest_103",
            "dag_longest_edgeboundary",
            "O_N_2_QUAD_KAHNTOPOLOGICALDAG",
            "DistributedKV_KahnTopologicalDag",
            195,
            4,
            1.6,
            72.4,
            "KahnTopologicalDagEdgeBoundary_dag_longest_Probe_103"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_course_prereq_104",
            "course_prereq_faultrecovery",
            "O_1_CONST_KAHNTOPOLOGICALDAG",
            "CloudInfra_KahnTopologicalDag",
            25,
            5,
            1.75,
            91.0,
            "KahnTopologicalDagFaultRecovery_course_prereq_Probe_104"
        ));
        batch.add(new KahnTopologicalDagScenarioSpec(
            "kahn_topological_dag_parallel_stage_105",
            "parallel_stage_shardrebalance",
            "O_LOG_N_KAHNTOPOLOGICALDAG",
            "HyperScaleDB_KahnTopologicalDag",
            43,
            1,
            1.9,
            96.0,
            "KahnTopologicalDagShardRebalance_parallel_stage_Probe_105"
        ));
        return batch;
    }

    public double computeKahnTopologicalDagIndegreeZeroMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KahnTopologicalDag.indegree_zero");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKahnTopologicalDagCycleGuardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KahnTopologicalDag.cycle_guard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKahnTopologicalDagDagLongestMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KahnTopologicalDag.dag_longest");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKahnTopologicalDagCoursePrereqMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KahnTopologicalDag.course_prereq");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKahnTopologicalDagParallelStageMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KahnTopologicalDag.parallel_stage");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
