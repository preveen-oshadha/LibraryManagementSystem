
package reports;

/**
 *
 * @author Oshadha Preveen
 */
public interface ReportElement {
    void accept(ReportVisitor visitor);
}
