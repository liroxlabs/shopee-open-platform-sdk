package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_size_chart_detail}: the table
 * template of a size chart.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartDetailResult {

    /** ID of the size chart. */
    private Integer sizeChartId;

    /** Name of the size chart. */
    private String sizeChartName;

    /** The size chart table. */
    private SizeChartTableEntry sizeChartTable;

    /** The size chart table. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartTableEntry {

        /** Column list of the table. */
        private List<ColumnEntry> columnList;

        public SizeChartTableEntry() {
        }

        /** One column: one measurement and its values. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class ColumnEntry {

            /** The column header (measurement). */
            private MeasurementEntry measurement;

            /** The measurement values of the column. */
            private List<MeasurementValueEntry> measurementValueList;

            public ColumnEntry() {
            }
        }

        /** A measurement (column header). */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class MeasurementEntry {

            /**
             * Measurement type: "Single Dropdown", "Input Single
             * Number", "Input Range Number".
             */
            private String inputType;

            /** Unit of the measurement. */
            private String unit;

            /** Display name of the column header. */
            private String displayName;

            public MeasurementEntry() {
            }
        }

        /** One measurement value. */
        @Getter
        @Setter
        @ToString
        @EqualsAndHashCode
        public static class MeasurementValueEntry {

            /** Value (single input number). */
            private Float value;

            /** Range start (input range number). */
            private Float minValue;

            /** Range end (input range number). */
            private Float maxValue;

            /** Option (single dropdown). */
            private String option;

            public MeasurementValueEntry() {
            }
        }
    }
}