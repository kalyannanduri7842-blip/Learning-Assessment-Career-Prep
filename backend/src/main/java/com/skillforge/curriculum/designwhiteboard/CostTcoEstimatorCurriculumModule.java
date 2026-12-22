package com.skillforge.curriculum.designwhiteboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CostTcoEstimatorCurriculumModule {

    public record CostTcoEstimatorScenarioSpec(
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

    public record CostTcoEstimatorEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<CostTcoEstimatorScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, CostTcoEstimatorScenarioSpec> registryIndex = new LinkedHashMap<>();

    public CostTcoEstimatorCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<CostTcoEstimatorScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public CostTcoEstimatorEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<CostTcoEstimatorScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new CostTcoEstimatorEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<CostTcoEstimatorScenarioSpec> loadPhaseOneEntries() {
        List<CostTcoEstimatorScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_001",
            "compute_vcpu_fleet_edgeboundary",
            "O_LOG_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            33,
            2,
            1.15,
            96.0,
            "CostTcoEstimatorEdgeBoundary_compute_vcpu_fleet_Probe_001"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_002",
            "nat_cross_az_gb_faultrecovery",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            65,
            3,
            1.3,
            91.7,
            "CostTcoEstimatorFaultRecovery_nat_cross_az_gb_Probe_002"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_003",
            "iops_gp3_provision_shardrebalance",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            103,
            4,
            1.45,
            87.0,
            "CostTcoEstimatorShardRebalance_iops_gp3_provision_Probe_003"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_004",
            "egress_cdn_tier_lockcontention",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            145,
            5,
            1.6,
            81.1,
            "CostTcoEstimatorLockContention_egress_cdn_tier_Probe_004"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_005",
            "cache_ram_budget_invariantaudit",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            215,
            1,
            1.75,
            72.4,
            "CostTcoEstimatorInvariantAudit_cache_ram_budget_Probe_005"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_006",
            "compute_vcpu_fleet_failoverdrill",
            "O_1_CONST_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            45,
            2,
            1.9,
            91.0,
            "CostTcoEstimatorFailoverDrill_compute_vcpu_fleet_Probe_006"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_007",
            "nat_cross_az_gb_productiontrace",
            "O_LOG_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            63,
            3,
            2.05,
            96.0,
            "CostTcoEstimatorProductionTrace_nat_cross_az_gb_Probe_007"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_008",
            "iops_gp3_provision_baseline",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            95,
            4,
            2.2,
            93.1,
            "CostTcoEstimatorBaseline_iops_gp3_provision_Probe_008"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_009",
            "egress_cdn_tier_streamingload",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            133,
            5,
            1.0,
            88.4,
            "CostTcoEstimatorStreamingLoad_egress_cdn_tier_Probe_009"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_010",
            "cache_ram_budget_scaleout",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            175,
            1,
            1.15,
            82.5,
            "CostTcoEstimatorScaleOut_cache_ram_budget_Probe_010"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_011",
            "compute_vcpu_fleet_latencybudget",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            245,
            2,
            1.3,
            73.8,
            "CostTcoEstimatorLatencyBudget_compute_vcpu_fleet_Probe_011"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_012",
            "nat_cross_az_gb_memoryceiling",
            "O_1_CONST_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            75,
            3,
            1.45,
            92.4,
            "CostTcoEstimatorMemoryCeiling_nat_cross_az_gb_Probe_012"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_013",
            "iops_gp3_provision_regressioncheck",
            "O_LOG_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            93,
            4,
            1.6,
            89.4,
            "CostTcoEstimatorRegressionCheck_iops_gp3_provision_Probe_013"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_014",
            "egress_cdn_tier_zerodowntime",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            125,
            5,
            1.75,
            94.5,
            "CostTcoEstimatorZeroDowntime_egress_cdn_tier_Probe_014"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_015",
            "cache_ram_budget_staffreview",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            163,
            1,
            1.9,
            89.8,
            "CostTcoEstimatorStaffReview_cache_ram_budget_Probe_015"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_016",
            "compute_vcpu_fleet_edgeboundary",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            205,
            2,
            2.05,
            83.9,
            "CostTcoEstimatorEdgeBoundary_compute_vcpu_fleet_Probe_016"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_017",
            "nat_cross_az_gb_faultrecovery",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            190,
            3,
            2.2,
            75.2,
            "CostTcoEstimatorFaultRecovery_nat_cross_az_gb_Probe_017"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_018",
            "iops_gp3_provision_shardrebalance",
            "O_1_CONST_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            20,
            4,
            1.0,
            93.8,
            "CostTcoEstimatorShardRebalance_iops_gp3_provision_Probe_018"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_019",
            "egress_cdn_tier_lockcontention",
            "O_LOG_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            38,
            5,
            1.15,
            90.8,
            "CostTcoEstimatorLockContention_egress_cdn_tier_Probe_019"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_020",
            "cache_ram_budget_invariantaudit",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            70,
            1,
            1.3,
            86.1,
            "CostTcoEstimatorInvariantAudit_cache_ram_budget_Probe_020"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_021",
            "compute_vcpu_fleet_failoverdrill",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            108,
            2,
            1.45,
            91.2,
            "CostTcoEstimatorFailoverDrill_compute_vcpu_fleet_Probe_021"
        ));
        return batch;
    }

    private static List<CostTcoEstimatorScenarioSpec> loadPhaseTwoEntries() {
        List<CostTcoEstimatorScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_022",
            "nat_cross_az_gb_lockcontention",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            215,
            3,
            1.6,
            78.0,
            "CostTcoEstimatorLockContention_nat_cross_az_gb_Probe_022"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_023",
            "iops_gp3_provision_invariantaudit",
            "O_1_CONST_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            45,
            4,
            1.75,
            96.0,
            "CostTcoEstimatorInvariantAudit_iops_gp3_provision_Probe_023"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_024",
            "egress_cdn_tier_failoverdrill",
            "O_LOG_N_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            63,
            5,
            1.9,
            93.6,
            "CostTcoEstimatorFailoverDrill_egress_cdn_tier_Probe_024"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_025",
            "cache_ram_budget_productiontrace",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            95,
            1,
            2.05,
            88.9,
            "CostTcoEstimatorProductionTrace_cache_ram_budget_Probe_025"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_026",
            "compute_vcpu_fleet_baseline",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            133,
            2,
            2.2,
            84.2,
            "CostTcoEstimatorBaseline_compute_vcpu_fleet_Probe_026"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_027",
            "nat_cross_az_gb_streamingload",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            175,
            3,
            1.0,
            78.3,
            "CostTcoEstimatorStreamingLoad_nat_cross_az_gb_Probe_027"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_028",
            "iops_gp3_provision_scaleout",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            245,
            4,
            1.15,
            79.4,
            "CostTcoEstimatorScaleOut_iops_gp3_provision_Probe_028"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_029",
            "egress_cdn_tier_latencybudget",
            "O_1_CONST_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            75,
            5,
            1.3,
            96.0,
            "CostTcoEstimatorLatencyBudget_egress_cdn_tier_Probe_029"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_030",
            "cache_ram_budget_memoryceiling",
            "O_LOG_N_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            93,
            1,
            1.45,
            95.0,
            "CostTcoEstimatorMemoryCeiling_cache_ram_budget_Probe_030"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_031",
            "compute_vcpu_fleet_regressioncheck",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            125,
            2,
            1.6,
            90.3,
            "CostTcoEstimatorRegressionCheck_compute_vcpu_fleet_Probe_031"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_032",
            "nat_cross_az_gb_zerodowntime",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            163,
            3,
            1.75,
            85.6,
            "CostTcoEstimatorZeroDowntime_nat_cross_az_gb_Probe_032"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_033",
            "iops_gp3_provision_staffreview",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            205,
            4,
            1.9,
            79.7,
            "CostTcoEstimatorStaffReview_iops_gp3_provision_Probe_033"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_034",
            "egress_cdn_tier_edgeboundary",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            190,
            5,
            2.05,
            71.0,
            "CostTcoEstimatorEdgeBoundary_egress_cdn_tier_Probe_034"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_035",
            "cache_ram_budget_faultrecovery",
            "O_1_CONST_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            20,
            1,
            2.2,
            96.0,
            "CostTcoEstimatorFaultRecovery_cache_ram_budget_Probe_035"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_036",
            "compute_vcpu_fleet_shardrebalance",
            "O_LOG_N_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            38,
            2,
            1.0,
            96.0,
            "CostTcoEstimatorShardRebalance_compute_vcpu_fleet_Probe_036"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_037",
            "nat_cross_az_gb_lockcontention",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            70,
            3,
            1.15,
            91.7,
            "CostTcoEstimatorLockContention_nat_cross_az_gb_Probe_037"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_038",
            "iops_gp3_provision_invariantaudit",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            108,
            4,
            1.3,
            87.0,
            "CostTcoEstimatorInvariantAudit_iops_gp3_provision_Probe_038"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_039",
            "egress_cdn_tier_failoverdrill",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            150,
            5,
            1.45,
            81.1,
            "CostTcoEstimatorFailoverDrill_egress_cdn_tier_Probe_039"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_040",
            "cache_ram_budget_productiontrace",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            220,
            1,
            1.6,
            72.4,
            "CostTcoEstimatorProductionTrace_cache_ram_budget_Probe_040"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_041",
            "compute_vcpu_fleet_baseline",
            "O_1_CONST_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            50,
            2,
            1.75,
            91.0,
            "CostTcoEstimatorBaseline_compute_vcpu_fleet_Probe_041"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_042",
            "nat_cross_az_gb_streamingload",
            "O_LOG_N_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            68,
            3,
            1.9,
            96.0,
            "CostTcoEstimatorStreamingLoad_nat_cross_az_gb_Probe_042"
        ));
        return batch;
    }

    private static List<CostTcoEstimatorScenarioSpec> loadPhaseThreeEntries() {
        List<CostTcoEstimatorScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_043",
            "iops_gp3_provision_productiontrace",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            133,
            4,
            2.05,
            89.8,
            "CostTcoEstimatorProductionTrace_iops_gp3_provision_Probe_043"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_044",
            "egress_cdn_tier_baseline",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            175,
            5,
            2.2,
            83.9,
            "CostTcoEstimatorBaseline_egress_cdn_tier_Probe_044"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_045",
            "cache_ram_budget_streamingload",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            245,
            1,
            1.0,
            75.2,
            "CostTcoEstimatorStreamingLoad_cache_ram_budget_Probe_045"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_046",
            "compute_vcpu_fleet_scaleout",
            "O_1_CONST_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            75,
            2,
            1.15,
            93.8,
            "CostTcoEstimatorScaleOut_compute_vcpu_fleet_Probe_046"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_047",
            "nat_cross_az_gb_latencybudget",
            "O_LOG_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            93,
            3,
            1.3,
            90.8,
            "CostTcoEstimatorLatencyBudget_nat_cross_az_gb_Probe_047"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_048",
            "iops_gp3_provision_memoryceiling",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            125,
            4,
            1.45,
            86.1,
            "CostTcoEstimatorMemoryCeiling_iops_gp3_provision_Probe_048"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_049",
            "egress_cdn_tier_regressioncheck",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            163,
            5,
            1.6,
            91.2,
            "CostTcoEstimatorRegressionCheck_egress_cdn_tier_Probe_049"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_050",
            "cache_ram_budget_zerodowntime",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            205,
            1,
            1.75,
            85.3,
            "CostTcoEstimatorZeroDowntime_cache_ram_budget_Probe_050"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_051",
            "compute_vcpu_fleet_staffreview",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            190,
            2,
            1.9,
            76.6,
            "CostTcoEstimatorStaffReview_compute_vcpu_fleet_Probe_051"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_052",
            "nat_cross_az_gb_edgeboundary",
            "O_1_CONST_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            20,
            3,
            2.05,
            95.2,
            "CostTcoEstimatorEdgeBoundary_nat_cross_az_gb_Probe_052"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_053",
            "iops_gp3_provision_faultrecovery",
            "O_LOG_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            38,
            4,
            2.2,
            92.2,
            "CostTcoEstimatorFaultRecovery_iops_gp3_provision_Probe_053"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_054",
            "egress_cdn_tier_shardrebalance",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            70,
            5,
            1.0,
            87.5,
            "CostTcoEstimatorShardRebalance_egress_cdn_tier_Probe_054"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_055",
            "cache_ram_budget_lockcontention",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            108,
            1,
            1.15,
            82.8,
            "CostTcoEstimatorLockContention_cache_ram_budget_Probe_055"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_056",
            "compute_vcpu_fleet_invariantaudit",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            150,
            2,
            1.3,
            86.7,
            "CostTcoEstimatorInvariantAudit_compute_vcpu_fleet_Probe_056"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_057",
            "nat_cross_az_gb_failoverdrill",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            220,
            3,
            1.45,
            78.0,
            "CostTcoEstimatorFailoverDrill_nat_cross_az_gb_Probe_057"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_058",
            "iops_gp3_provision_productiontrace",
            "O_1_CONST_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            50,
            4,
            1.6,
            96.0,
            "CostTcoEstimatorProductionTrace_iops_gp3_provision_Probe_058"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_059",
            "egress_cdn_tier_baseline",
            "O_LOG_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            68,
            5,
            1.75,
            93.6,
            "CostTcoEstimatorBaseline_egress_cdn_tier_Probe_059"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_060",
            "cache_ram_budget_streamingload",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            100,
            1,
            1.9,
            88.9,
            "CostTcoEstimatorStreamingLoad_cache_ram_budget_Probe_060"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_061",
            "compute_vcpu_fleet_scaleout",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            138,
            2,
            2.05,
            84.2,
            "CostTcoEstimatorScaleOut_compute_vcpu_fleet_Probe_061"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_062",
            "nat_cross_az_gb_latencybudget",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            180,
            3,
            2.2,
            78.3,
            "CostTcoEstimatorLatencyBudget_nat_cross_az_gb_Probe_062"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_063",
            "iops_gp3_provision_memoryceiling",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            250,
            4,
            1.0,
            79.4,
            "CostTcoEstimatorMemoryCeiling_iops_gp3_provision_Probe_063"
        ));
        return batch;
    }

    private static List<CostTcoEstimatorScenarioSpec> loadPhaseFourEntries() {
        List<CostTcoEstimatorScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_064",
            "egress_cdn_tier_scaleout",
            "O_LOG_N_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            93,
            5,
            1.15,
            96.0,
            "CostTcoEstimatorScaleOut_egress_cdn_tier_Probe_064"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_065",
            "cache_ram_budget_latencybudget",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            125,
            1,
            1.3,
            91.7,
            "CostTcoEstimatorLatencyBudget_cache_ram_budget_Probe_065"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_066",
            "compute_vcpu_fleet_memoryceiling",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            163,
            2,
            1.45,
            87.0,
            "CostTcoEstimatorMemoryCeiling_compute_vcpu_fleet_Probe_066"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_067",
            "nat_cross_az_gb_regressioncheck",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            205,
            3,
            1.6,
            81.1,
            "CostTcoEstimatorRegressionCheck_nat_cross_az_gb_Probe_067"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_068",
            "iops_gp3_provision_zerodowntime",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            190,
            4,
            1.75,
            72.4,
            "CostTcoEstimatorZeroDowntime_iops_gp3_provision_Probe_068"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_069",
            "egress_cdn_tier_staffreview",
            "O_1_CONST_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            20,
            5,
            1.9,
            91.0,
            "CostTcoEstimatorStaffReview_egress_cdn_tier_Probe_069"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_070",
            "cache_ram_budget_edgeboundary",
            "O_LOG_N_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            38,
            1,
            2.05,
            96.0,
            "CostTcoEstimatorEdgeBoundary_cache_ram_budget_Probe_070"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_071",
            "compute_vcpu_fleet_faultrecovery",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            70,
            2,
            2.2,
            93.1,
            "CostTcoEstimatorFaultRecovery_compute_vcpu_fleet_Probe_071"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_072",
            "nat_cross_az_gb_shardrebalance",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            108,
            3,
            1.0,
            88.4,
            "CostTcoEstimatorShardRebalance_nat_cross_az_gb_Probe_072"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_073",
            "iops_gp3_provision_lockcontention",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            150,
            4,
            1.15,
            82.5,
            "CostTcoEstimatorLockContention_iops_gp3_provision_Probe_073"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_074",
            "egress_cdn_tier_invariantaudit",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            220,
            5,
            1.3,
            73.8,
            "CostTcoEstimatorInvariantAudit_egress_cdn_tier_Probe_074"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_075",
            "cache_ram_budget_failoverdrill",
            "O_1_CONST_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            50,
            1,
            1.45,
            92.4,
            "CostTcoEstimatorFailoverDrill_cache_ram_budget_Probe_075"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_076",
            "compute_vcpu_fleet_productiontrace",
            "O_LOG_N_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            68,
            2,
            1.6,
            89.4,
            "CostTcoEstimatorProductionTrace_compute_vcpu_fleet_Probe_076"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_077",
            "nat_cross_az_gb_baseline",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            100,
            3,
            1.75,
            94.5,
            "CostTcoEstimatorBaseline_nat_cross_az_gb_Probe_077"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_078",
            "iops_gp3_provision_streamingload",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            138,
            4,
            1.9,
            89.8,
            "CostTcoEstimatorStreamingLoad_iops_gp3_provision_Probe_078"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_079",
            "egress_cdn_tier_scaleout",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            180,
            5,
            2.05,
            83.9,
            "CostTcoEstimatorScaleOut_egress_cdn_tier_Probe_079"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_080",
            "cache_ram_budget_latencybudget",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "StreamIngest_CostTcoEstimator",
            250,
            1,
            2.2,
            75.2,
            "CostTcoEstimatorLatencyBudget_cache_ram_budget_Probe_080"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_081",
            "compute_vcpu_fleet_memoryceiling",
            "O_1_CONST_COSTTCOESTIMATOR",
            "FinTechLedger_CostTcoEstimator",
            80,
            2,
            1.0,
            93.8,
            "CostTcoEstimatorMemoryCeiling_compute_vcpu_fleet_Probe_081"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_082",
            "nat_cross_az_gb_regressioncheck",
            "O_LOG_N_COSTTCOESTIMATOR",
            "EdgeSecurity_CostTcoEstimator",
            98,
            3,
            1.15,
            90.8,
            "CostTcoEstimatorRegressionCheck_nat_cross_az_gb_Probe_082"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_083",
            "iops_gp3_provision_zerodowntime",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "CorePlatform_CostTcoEstimator",
            130,
            4,
            1.3,
            86.1,
            "CostTcoEstimatorZeroDowntime_iops_gp3_provision_Probe_083"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_084",
            "egress_cdn_tier_staffreview",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "AutonomousML_CostTcoEstimator",
            168,
            5,
            1.45,
            91.2,
            "CostTcoEstimatorStaffReview_egress_cdn_tier_Probe_084"
        ));
        return batch;
    }

    private static List<CostTcoEstimatorScenarioSpec> loadPhaseFiveEntries() {
        List<CostTcoEstimatorScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_085",
            "cache_ram_budget_regressioncheck",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            190,
            1,
            1.6,
            78.0,
            "CostTcoEstimatorRegressionCheck_cache_ram_budget_Probe_085"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_086",
            "compute_vcpu_fleet_zerodowntime",
            "O_1_CONST_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            20,
            2,
            1.75,
            96.0,
            "CostTcoEstimatorZeroDowntime_compute_vcpu_fleet_Probe_086"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_087",
            "nat_cross_az_gb_staffreview",
            "O_LOG_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            38,
            3,
            1.9,
            93.6,
            "CostTcoEstimatorStaffReview_nat_cross_az_gb_Probe_087"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_088",
            "iops_gp3_provision_edgeboundary",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            70,
            4,
            2.05,
            88.9,
            "CostTcoEstimatorEdgeBoundary_iops_gp3_provision_Probe_088"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_089",
            "egress_cdn_tier_faultrecovery",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            108,
            5,
            2.2,
            84.2,
            "CostTcoEstimatorFaultRecovery_egress_cdn_tier_Probe_089"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_090",
            "cache_ram_budget_shardrebalance",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            150,
            1,
            1.0,
            78.3,
            "CostTcoEstimatorShardRebalance_cache_ram_budget_Probe_090"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_091",
            "compute_vcpu_fleet_lockcontention",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            220,
            2,
            1.15,
            79.4,
            "CostTcoEstimatorLockContention_compute_vcpu_fleet_Probe_091"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_092",
            "nat_cross_az_gb_invariantaudit",
            "O_1_CONST_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            50,
            3,
            1.3,
            96.0,
            "CostTcoEstimatorInvariantAudit_nat_cross_az_gb_Probe_092"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_093",
            "iops_gp3_provision_failoverdrill",
            "O_LOG_N_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            68,
            4,
            1.45,
            95.0,
            "CostTcoEstimatorFailoverDrill_iops_gp3_provision_Probe_093"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_094",
            "egress_cdn_tier_productiontrace",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            100,
            5,
            1.6,
            90.3,
            "CostTcoEstimatorProductionTrace_egress_cdn_tier_Probe_094"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_095",
            "cache_ram_budget_baseline",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            138,
            1,
            1.75,
            85.6,
            "CostTcoEstimatorBaseline_cache_ram_budget_Probe_095"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_096",
            "compute_vcpu_fleet_streamingload",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            180,
            2,
            1.9,
            79.7,
            "CostTcoEstimatorStreamingLoad_compute_vcpu_fleet_Probe_096"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_097",
            "nat_cross_az_gb_scaleout",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            250,
            3,
            2.05,
            71.0,
            "CostTcoEstimatorScaleOut_nat_cross_az_gb_Probe_097"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_098",
            "iops_gp3_provision_latencybudget",
            "O_1_CONST_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            80,
            4,
            2.2,
            96.0,
            "CostTcoEstimatorLatencyBudget_iops_gp3_provision_Probe_098"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_099",
            "egress_cdn_tier_memoryceiling",
            "O_LOG_N_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            98,
            5,
            1.0,
            96.0,
            "CostTcoEstimatorMemoryCeiling_egress_cdn_tier_Probe_099"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_100",
            "cache_ram_budget_regressioncheck",
            "O_N_LINEAR_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            130,
            1,
            1.15,
            91.7,
            "CostTcoEstimatorRegressionCheck_cache_ram_budget_Probe_100"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_compute_vcpu_fleet_101",
            "compute_vcpu_fleet_zerodowntime",
            "O_N_LOG_N_COSTTCOESTIMATOR",
            "DevProductivity_CostTcoEstimator",
            168,
            2,
            1.3,
            87.0,
            "CostTcoEstimatorZeroDowntime_compute_vcpu_fleet_Probe_101"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_nat_cross_az_gb_102",
            "nat_cross_az_gb_staffreview",
            "O_N_SQRT_N_COSTTCOESTIMATOR",
            "RealTimeAds_CostTcoEstimator",
            125,
            3,
            1.45,
            81.1,
            "CostTcoEstimatorStaffReview_nat_cross_az_gb_Probe_102"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_iops_gp3_provision_103",
            "iops_gp3_provision_edgeboundary",
            "O_N_2_QUAD_COSTTCOESTIMATOR",
            "DistributedKV_CostTcoEstimator",
            195,
            4,
            1.6,
            72.4,
            "CostTcoEstimatorEdgeBoundary_iops_gp3_provision_Probe_103"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_egress_cdn_tier_104",
            "egress_cdn_tier_faultrecovery",
            "O_1_CONST_COSTTCOESTIMATOR",
            "CloudInfra_CostTcoEstimator",
            25,
            5,
            1.75,
            91.0,
            "CostTcoEstimatorFaultRecovery_egress_cdn_tier_Probe_104"
        ));
        batch.add(new CostTcoEstimatorScenarioSpec(
            "cost_tco_estimator_cache_ram_budget_105",
            "cache_ram_budget_shardrebalance",
            "O_LOG_N_COSTTCOESTIMATOR",
            "HyperScaleDB_CostTcoEstimator",
            43,
            1,
            1.9,
            96.0,
            "CostTcoEstimatorShardRebalance_cache_ram_budget_Probe_105"
        ));
        return batch;
    }

    public double computeCostTcoEstimatorComputeVcpuFleetMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CostTcoEstimator.compute_vcpu_fleet");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCostTcoEstimatorNatCrossAzGbMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CostTcoEstimator.nat_cross_az_gb");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCostTcoEstimatorIopsGp3ProvisionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CostTcoEstimator.iops_gp3_provision");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCostTcoEstimatorEgressCdnTierMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CostTcoEstimator.egress_cdn_tier");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCostTcoEstimatorCacheRamBudgetMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CostTcoEstimator.cache_ram_budget");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
