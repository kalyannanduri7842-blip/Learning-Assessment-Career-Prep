package com.skillforge.curriculum.appsec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SqliXssSanitizerCurriculumModule {

    public record SqliXssSanitizerScenarioSpec(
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

    public record SqliXssSanitizerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SqliXssSanitizerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SqliXssSanitizerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SqliXssSanitizerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SqliXssSanitizerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SqliXssSanitizerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SqliXssSanitizerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SqliXssSanitizerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SqliXssSanitizerScenarioSpec> loadPhaseOneEntries() {
        List<SqliXssSanitizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_001",
            "parameterized_bind_edgeboundary",
            "O_LOG_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            33,
            2,
            1.15,
            96.0,
            "SqliXssSanitizerEdgeBoundary_parameterized_bind_Probe_001"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_002",
            "csp_strict_nonce_faultrecovery",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            65,
            3,
            1.3,
            91.7,
            "SqliXssSanitizerFaultRecovery_csp_strict_nonce_Probe_002"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_003",
            "dom_purify_sink_shardrebalance",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            103,
            4,
            1.45,
            87.0,
            "SqliXssSanitizerShardRebalance_dom_purify_sink_Probe_003"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_004",
            "ssrf_metadata_block_lockcontention",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            145,
            5,
            1.6,
            81.1,
            "SqliXssSanitizerLockContention_ssrf_metadata_block_Probe_004"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_005",
            "path_canonical_invariantaudit",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            215,
            1,
            1.75,
            72.4,
            "SqliXssSanitizerInvariantAudit_path_canonical_Probe_005"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_006",
            "parameterized_bind_failoverdrill",
            "O_1_CONST_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            45,
            2,
            1.9,
            91.0,
            "SqliXssSanitizerFailoverDrill_parameterized_bind_Probe_006"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_007",
            "csp_strict_nonce_productiontrace",
            "O_LOG_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            63,
            3,
            2.05,
            96.0,
            "SqliXssSanitizerProductionTrace_csp_strict_nonce_Probe_007"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_008",
            "dom_purify_sink_baseline",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            95,
            4,
            2.2,
            93.1,
            "SqliXssSanitizerBaseline_dom_purify_sink_Probe_008"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_009",
            "ssrf_metadata_block_streamingload",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            133,
            5,
            1.0,
            88.4,
            "SqliXssSanitizerStreamingLoad_ssrf_metadata_block_Probe_009"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_010",
            "path_canonical_scaleout",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            175,
            1,
            1.15,
            82.5,
            "SqliXssSanitizerScaleOut_path_canonical_Probe_010"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_011",
            "parameterized_bind_latencybudget",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            245,
            2,
            1.3,
            73.8,
            "SqliXssSanitizerLatencyBudget_parameterized_bind_Probe_011"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_012",
            "csp_strict_nonce_memoryceiling",
            "O_1_CONST_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            75,
            3,
            1.45,
            92.4,
            "SqliXssSanitizerMemoryCeiling_csp_strict_nonce_Probe_012"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_013",
            "dom_purify_sink_regressioncheck",
            "O_LOG_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            93,
            4,
            1.6,
            89.4,
            "SqliXssSanitizerRegressionCheck_dom_purify_sink_Probe_013"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_014",
            "ssrf_metadata_block_zerodowntime",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            125,
            5,
            1.75,
            94.5,
            "SqliXssSanitizerZeroDowntime_ssrf_metadata_block_Probe_014"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_015",
            "path_canonical_staffreview",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            163,
            1,
            1.9,
            89.8,
            "SqliXssSanitizerStaffReview_path_canonical_Probe_015"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_016",
            "parameterized_bind_edgeboundary",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            205,
            2,
            2.05,
            83.9,
            "SqliXssSanitizerEdgeBoundary_parameterized_bind_Probe_016"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_017",
            "csp_strict_nonce_faultrecovery",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            190,
            3,
            2.2,
            75.2,
            "SqliXssSanitizerFaultRecovery_csp_strict_nonce_Probe_017"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_018",
            "dom_purify_sink_shardrebalance",
            "O_1_CONST_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            20,
            4,
            1.0,
            93.8,
            "SqliXssSanitizerShardRebalance_dom_purify_sink_Probe_018"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_019",
            "ssrf_metadata_block_lockcontention",
            "O_LOG_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            38,
            5,
            1.15,
            90.8,
            "SqliXssSanitizerLockContention_ssrf_metadata_block_Probe_019"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_020",
            "path_canonical_invariantaudit",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            70,
            1,
            1.3,
            86.1,
            "SqliXssSanitizerInvariantAudit_path_canonical_Probe_020"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_021",
            "parameterized_bind_failoverdrill",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            108,
            2,
            1.45,
            91.2,
            "SqliXssSanitizerFailoverDrill_parameterized_bind_Probe_021"
        ));
        return batch;
    }

    private static List<SqliXssSanitizerScenarioSpec> loadPhaseTwoEntries() {
        List<SqliXssSanitizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_022",
            "csp_strict_nonce_lockcontention",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            215,
            3,
            1.6,
            78.0,
            "SqliXssSanitizerLockContention_csp_strict_nonce_Probe_022"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_023",
            "dom_purify_sink_invariantaudit",
            "O_1_CONST_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            45,
            4,
            1.75,
            96.0,
            "SqliXssSanitizerInvariantAudit_dom_purify_sink_Probe_023"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_024",
            "ssrf_metadata_block_failoverdrill",
            "O_LOG_N_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            63,
            5,
            1.9,
            93.6,
            "SqliXssSanitizerFailoverDrill_ssrf_metadata_block_Probe_024"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_025",
            "path_canonical_productiontrace",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            95,
            1,
            2.05,
            88.9,
            "SqliXssSanitizerProductionTrace_path_canonical_Probe_025"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_026",
            "parameterized_bind_baseline",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            133,
            2,
            2.2,
            84.2,
            "SqliXssSanitizerBaseline_parameterized_bind_Probe_026"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_027",
            "csp_strict_nonce_streamingload",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            175,
            3,
            1.0,
            78.3,
            "SqliXssSanitizerStreamingLoad_csp_strict_nonce_Probe_027"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_028",
            "dom_purify_sink_scaleout",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            245,
            4,
            1.15,
            79.4,
            "SqliXssSanitizerScaleOut_dom_purify_sink_Probe_028"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_029",
            "ssrf_metadata_block_latencybudget",
            "O_1_CONST_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            75,
            5,
            1.3,
            96.0,
            "SqliXssSanitizerLatencyBudget_ssrf_metadata_block_Probe_029"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_030",
            "path_canonical_memoryceiling",
            "O_LOG_N_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            93,
            1,
            1.45,
            95.0,
            "SqliXssSanitizerMemoryCeiling_path_canonical_Probe_030"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_031",
            "parameterized_bind_regressioncheck",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            125,
            2,
            1.6,
            90.3,
            "SqliXssSanitizerRegressionCheck_parameterized_bind_Probe_031"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_032",
            "csp_strict_nonce_zerodowntime",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            163,
            3,
            1.75,
            85.6,
            "SqliXssSanitizerZeroDowntime_csp_strict_nonce_Probe_032"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_033",
            "dom_purify_sink_staffreview",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            205,
            4,
            1.9,
            79.7,
            "SqliXssSanitizerStaffReview_dom_purify_sink_Probe_033"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_034",
            "ssrf_metadata_block_edgeboundary",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            190,
            5,
            2.05,
            71.0,
            "SqliXssSanitizerEdgeBoundary_ssrf_metadata_block_Probe_034"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_035",
            "path_canonical_faultrecovery",
            "O_1_CONST_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            20,
            1,
            2.2,
            96.0,
            "SqliXssSanitizerFaultRecovery_path_canonical_Probe_035"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_036",
            "parameterized_bind_shardrebalance",
            "O_LOG_N_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            38,
            2,
            1.0,
            96.0,
            "SqliXssSanitizerShardRebalance_parameterized_bind_Probe_036"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_037",
            "csp_strict_nonce_lockcontention",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            70,
            3,
            1.15,
            91.7,
            "SqliXssSanitizerLockContention_csp_strict_nonce_Probe_037"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_038",
            "dom_purify_sink_invariantaudit",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            108,
            4,
            1.3,
            87.0,
            "SqliXssSanitizerInvariantAudit_dom_purify_sink_Probe_038"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_039",
            "ssrf_metadata_block_failoverdrill",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            150,
            5,
            1.45,
            81.1,
            "SqliXssSanitizerFailoverDrill_ssrf_metadata_block_Probe_039"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_040",
            "path_canonical_productiontrace",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            220,
            1,
            1.6,
            72.4,
            "SqliXssSanitizerProductionTrace_path_canonical_Probe_040"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_041",
            "parameterized_bind_baseline",
            "O_1_CONST_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            50,
            2,
            1.75,
            91.0,
            "SqliXssSanitizerBaseline_parameterized_bind_Probe_041"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_042",
            "csp_strict_nonce_streamingload",
            "O_LOG_N_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            68,
            3,
            1.9,
            96.0,
            "SqliXssSanitizerStreamingLoad_csp_strict_nonce_Probe_042"
        ));
        return batch;
    }

    private static List<SqliXssSanitizerScenarioSpec> loadPhaseThreeEntries() {
        List<SqliXssSanitizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_043",
            "dom_purify_sink_productiontrace",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            133,
            4,
            2.05,
            89.8,
            "SqliXssSanitizerProductionTrace_dom_purify_sink_Probe_043"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_044",
            "ssrf_metadata_block_baseline",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            175,
            5,
            2.2,
            83.9,
            "SqliXssSanitizerBaseline_ssrf_metadata_block_Probe_044"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_045",
            "path_canonical_streamingload",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            245,
            1,
            1.0,
            75.2,
            "SqliXssSanitizerStreamingLoad_path_canonical_Probe_045"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_046",
            "parameterized_bind_scaleout",
            "O_1_CONST_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            75,
            2,
            1.15,
            93.8,
            "SqliXssSanitizerScaleOut_parameterized_bind_Probe_046"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_047",
            "csp_strict_nonce_latencybudget",
            "O_LOG_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            93,
            3,
            1.3,
            90.8,
            "SqliXssSanitizerLatencyBudget_csp_strict_nonce_Probe_047"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_048",
            "dom_purify_sink_memoryceiling",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            125,
            4,
            1.45,
            86.1,
            "SqliXssSanitizerMemoryCeiling_dom_purify_sink_Probe_048"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_049",
            "ssrf_metadata_block_regressioncheck",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            163,
            5,
            1.6,
            91.2,
            "SqliXssSanitizerRegressionCheck_ssrf_metadata_block_Probe_049"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_050",
            "path_canonical_zerodowntime",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            205,
            1,
            1.75,
            85.3,
            "SqliXssSanitizerZeroDowntime_path_canonical_Probe_050"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_051",
            "parameterized_bind_staffreview",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            190,
            2,
            1.9,
            76.6,
            "SqliXssSanitizerStaffReview_parameterized_bind_Probe_051"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_052",
            "csp_strict_nonce_edgeboundary",
            "O_1_CONST_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            20,
            3,
            2.05,
            95.2,
            "SqliXssSanitizerEdgeBoundary_csp_strict_nonce_Probe_052"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_053",
            "dom_purify_sink_faultrecovery",
            "O_LOG_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            38,
            4,
            2.2,
            92.2,
            "SqliXssSanitizerFaultRecovery_dom_purify_sink_Probe_053"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_054",
            "ssrf_metadata_block_shardrebalance",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            70,
            5,
            1.0,
            87.5,
            "SqliXssSanitizerShardRebalance_ssrf_metadata_block_Probe_054"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_055",
            "path_canonical_lockcontention",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            108,
            1,
            1.15,
            82.8,
            "SqliXssSanitizerLockContention_path_canonical_Probe_055"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_056",
            "parameterized_bind_invariantaudit",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            150,
            2,
            1.3,
            86.7,
            "SqliXssSanitizerInvariantAudit_parameterized_bind_Probe_056"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_057",
            "csp_strict_nonce_failoverdrill",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            220,
            3,
            1.45,
            78.0,
            "SqliXssSanitizerFailoverDrill_csp_strict_nonce_Probe_057"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_058",
            "dom_purify_sink_productiontrace",
            "O_1_CONST_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            50,
            4,
            1.6,
            96.0,
            "SqliXssSanitizerProductionTrace_dom_purify_sink_Probe_058"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_059",
            "ssrf_metadata_block_baseline",
            "O_LOG_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            68,
            5,
            1.75,
            93.6,
            "SqliXssSanitizerBaseline_ssrf_metadata_block_Probe_059"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_060",
            "path_canonical_streamingload",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            100,
            1,
            1.9,
            88.9,
            "SqliXssSanitizerStreamingLoad_path_canonical_Probe_060"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_061",
            "parameterized_bind_scaleout",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            138,
            2,
            2.05,
            84.2,
            "SqliXssSanitizerScaleOut_parameterized_bind_Probe_061"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_062",
            "csp_strict_nonce_latencybudget",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            180,
            3,
            2.2,
            78.3,
            "SqliXssSanitizerLatencyBudget_csp_strict_nonce_Probe_062"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_063",
            "dom_purify_sink_memoryceiling",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            250,
            4,
            1.0,
            79.4,
            "SqliXssSanitizerMemoryCeiling_dom_purify_sink_Probe_063"
        ));
        return batch;
    }

    private static List<SqliXssSanitizerScenarioSpec> loadPhaseFourEntries() {
        List<SqliXssSanitizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_064",
            "ssrf_metadata_block_scaleout",
            "O_LOG_N_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            93,
            5,
            1.15,
            96.0,
            "SqliXssSanitizerScaleOut_ssrf_metadata_block_Probe_064"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_065",
            "path_canonical_latencybudget",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            125,
            1,
            1.3,
            91.7,
            "SqliXssSanitizerLatencyBudget_path_canonical_Probe_065"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_066",
            "parameterized_bind_memoryceiling",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            163,
            2,
            1.45,
            87.0,
            "SqliXssSanitizerMemoryCeiling_parameterized_bind_Probe_066"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_067",
            "csp_strict_nonce_regressioncheck",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            205,
            3,
            1.6,
            81.1,
            "SqliXssSanitizerRegressionCheck_csp_strict_nonce_Probe_067"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_068",
            "dom_purify_sink_zerodowntime",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            190,
            4,
            1.75,
            72.4,
            "SqliXssSanitizerZeroDowntime_dom_purify_sink_Probe_068"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_069",
            "ssrf_metadata_block_staffreview",
            "O_1_CONST_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            20,
            5,
            1.9,
            91.0,
            "SqliXssSanitizerStaffReview_ssrf_metadata_block_Probe_069"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_070",
            "path_canonical_edgeboundary",
            "O_LOG_N_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            38,
            1,
            2.05,
            96.0,
            "SqliXssSanitizerEdgeBoundary_path_canonical_Probe_070"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_071",
            "parameterized_bind_faultrecovery",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            70,
            2,
            2.2,
            93.1,
            "SqliXssSanitizerFaultRecovery_parameterized_bind_Probe_071"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_072",
            "csp_strict_nonce_shardrebalance",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            108,
            3,
            1.0,
            88.4,
            "SqliXssSanitizerShardRebalance_csp_strict_nonce_Probe_072"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_073",
            "dom_purify_sink_lockcontention",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            150,
            4,
            1.15,
            82.5,
            "SqliXssSanitizerLockContention_dom_purify_sink_Probe_073"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_074",
            "ssrf_metadata_block_invariantaudit",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            220,
            5,
            1.3,
            73.8,
            "SqliXssSanitizerInvariantAudit_ssrf_metadata_block_Probe_074"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_075",
            "path_canonical_failoverdrill",
            "O_1_CONST_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            50,
            1,
            1.45,
            92.4,
            "SqliXssSanitizerFailoverDrill_path_canonical_Probe_075"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_076",
            "parameterized_bind_productiontrace",
            "O_LOG_N_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            68,
            2,
            1.6,
            89.4,
            "SqliXssSanitizerProductionTrace_parameterized_bind_Probe_076"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_077",
            "csp_strict_nonce_baseline",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            100,
            3,
            1.75,
            94.5,
            "SqliXssSanitizerBaseline_csp_strict_nonce_Probe_077"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_078",
            "dom_purify_sink_streamingload",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            138,
            4,
            1.9,
            89.8,
            "SqliXssSanitizerStreamingLoad_dom_purify_sink_Probe_078"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_079",
            "ssrf_metadata_block_scaleout",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            180,
            5,
            2.05,
            83.9,
            "SqliXssSanitizerScaleOut_ssrf_metadata_block_Probe_079"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_080",
            "path_canonical_latencybudget",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "StreamIngest_SqliXssSanitizer",
            250,
            1,
            2.2,
            75.2,
            "SqliXssSanitizerLatencyBudget_path_canonical_Probe_080"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_081",
            "parameterized_bind_memoryceiling",
            "O_1_CONST_SQLIXSSSANITIZER",
            "FinTechLedger_SqliXssSanitizer",
            80,
            2,
            1.0,
            93.8,
            "SqliXssSanitizerMemoryCeiling_parameterized_bind_Probe_081"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_082",
            "csp_strict_nonce_regressioncheck",
            "O_LOG_N_SQLIXSSSANITIZER",
            "EdgeSecurity_SqliXssSanitizer",
            98,
            3,
            1.15,
            90.8,
            "SqliXssSanitizerRegressionCheck_csp_strict_nonce_Probe_082"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_083",
            "dom_purify_sink_zerodowntime",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "CorePlatform_SqliXssSanitizer",
            130,
            4,
            1.3,
            86.1,
            "SqliXssSanitizerZeroDowntime_dom_purify_sink_Probe_083"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_084",
            "ssrf_metadata_block_staffreview",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "AutonomousML_SqliXssSanitizer",
            168,
            5,
            1.45,
            91.2,
            "SqliXssSanitizerStaffReview_ssrf_metadata_block_Probe_084"
        ));
        return batch;
    }

    private static List<SqliXssSanitizerScenarioSpec> loadPhaseFiveEntries() {
        List<SqliXssSanitizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_085",
            "path_canonical_regressioncheck",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            190,
            1,
            1.6,
            78.0,
            "SqliXssSanitizerRegressionCheck_path_canonical_Probe_085"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_086",
            "parameterized_bind_zerodowntime",
            "O_1_CONST_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            20,
            2,
            1.75,
            96.0,
            "SqliXssSanitizerZeroDowntime_parameterized_bind_Probe_086"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_087",
            "csp_strict_nonce_staffreview",
            "O_LOG_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            38,
            3,
            1.9,
            93.6,
            "SqliXssSanitizerStaffReview_csp_strict_nonce_Probe_087"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_088",
            "dom_purify_sink_edgeboundary",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            70,
            4,
            2.05,
            88.9,
            "SqliXssSanitizerEdgeBoundary_dom_purify_sink_Probe_088"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_089",
            "ssrf_metadata_block_faultrecovery",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            108,
            5,
            2.2,
            84.2,
            "SqliXssSanitizerFaultRecovery_ssrf_metadata_block_Probe_089"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_090",
            "path_canonical_shardrebalance",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            150,
            1,
            1.0,
            78.3,
            "SqliXssSanitizerShardRebalance_path_canonical_Probe_090"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_091",
            "parameterized_bind_lockcontention",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            220,
            2,
            1.15,
            79.4,
            "SqliXssSanitizerLockContention_parameterized_bind_Probe_091"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_092",
            "csp_strict_nonce_invariantaudit",
            "O_1_CONST_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            50,
            3,
            1.3,
            96.0,
            "SqliXssSanitizerInvariantAudit_csp_strict_nonce_Probe_092"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_093",
            "dom_purify_sink_failoverdrill",
            "O_LOG_N_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            68,
            4,
            1.45,
            95.0,
            "SqliXssSanitizerFailoverDrill_dom_purify_sink_Probe_093"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_094",
            "ssrf_metadata_block_productiontrace",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            100,
            5,
            1.6,
            90.3,
            "SqliXssSanitizerProductionTrace_ssrf_metadata_block_Probe_094"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_095",
            "path_canonical_baseline",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            138,
            1,
            1.75,
            85.6,
            "SqliXssSanitizerBaseline_path_canonical_Probe_095"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_096",
            "parameterized_bind_streamingload",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            180,
            2,
            1.9,
            79.7,
            "SqliXssSanitizerStreamingLoad_parameterized_bind_Probe_096"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_097",
            "csp_strict_nonce_scaleout",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            250,
            3,
            2.05,
            71.0,
            "SqliXssSanitizerScaleOut_csp_strict_nonce_Probe_097"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_098",
            "dom_purify_sink_latencybudget",
            "O_1_CONST_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            80,
            4,
            2.2,
            96.0,
            "SqliXssSanitizerLatencyBudget_dom_purify_sink_Probe_098"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_099",
            "ssrf_metadata_block_memoryceiling",
            "O_LOG_N_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            98,
            5,
            1.0,
            96.0,
            "SqliXssSanitizerMemoryCeiling_ssrf_metadata_block_Probe_099"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_100",
            "path_canonical_regressioncheck",
            "O_N_LINEAR_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            130,
            1,
            1.15,
            91.7,
            "SqliXssSanitizerRegressionCheck_path_canonical_Probe_100"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_parameterized_bind_101",
            "parameterized_bind_zerodowntime",
            "O_N_LOG_N_SQLIXSSSANITIZER",
            "DevProductivity_SqliXssSanitizer",
            168,
            2,
            1.3,
            87.0,
            "SqliXssSanitizerZeroDowntime_parameterized_bind_Probe_101"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_csp_strict_nonce_102",
            "csp_strict_nonce_staffreview",
            "O_N_SQRT_N_SQLIXSSSANITIZER",
            "RealTimeAds_SqliXssSanitizer",
            125,
            3,
            1.45,
            81.1,
            "SqliXssSanitizerStaffReview_csp_strict_nonce_Probe_102"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_dom_purify_sink_103",
            "dom_purify_sink_edgeboundary",
            "O_N_2_QUAD_SQLIXSSSANITIZER",
            "DistributedKV_SqliXssSanitizer",
            195,
            4,
            1.6,
            72.4,
            "SqliXssSanitizerEdgeBoundary_dom_purify_sink_Probe_103"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_ssrf_metadata_block_104",
            "ssrf_metadata_block_faultrecovery",
            "O_1_CONST_SQLIXSSSANITIZER",
            "CloudInfra_SqliXssSanitizer",
            25,
            5,
            1.75,
            91.0,
            "SqliXssSanitizerFaultRecovery_ssrf_metadata_block_Probe_104"
        ));
        batch.add(new SqliXssSanitizerScenarioSpec(
            "sqli_xss_sanitizer_path_canonical_105",
            "path_canonical_shardrebalance",
            "O_LOG_N_SQLIXSSSANITIZER",
            "HyperScaleDB_SqliXssSanitizer",
            43,
            1,
            1.9,
            96.0,
            "SqliXssSanitizerShardRebalance_path_canonical_Probe_105"
        ));
        return batch;
    }

    public double computeSqliXssSanitizerParameterizedBindMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SqliXssSanitizer.parameterized_bind");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSqliXssSanitizerCspStrictNonceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SqliXssSanitizer.csp_strict_nonce");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSqliXssSanitizerDomPurifySinkMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SqliXssSanitizer.dom_purify_sink");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSqliXssSanitizerSsrfMetadataBlockMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SqliXssSanitizer.ssrf_metadata_block");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSqliXssSanitizerPathCanonicalMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SqliXssSanitizer.path_canonical");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
