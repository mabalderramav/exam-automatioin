package com.automation.core.utils.evaluators;

import lombok.extern.log4j.Log4j2;
import org.xml.sax.InputSource;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;

/**
 * Defines utility methods for evaluating XPath expressions.
 */
@Log4j2
public final class XPathEvaluator {

    /**
     * Private constructor for utility class.
     */
    private XPathEvaluator() {
        // Default constructor.
    }

    /**
     * Gets value from input XML according to XPath expression.
     *
     * @param inputXml        input XML.
     * @param xPathExpression XPath expression.
     * @return value from XML.
     */
    public static String getValue(final String inputXml, final String xPathExpression) {
        StringReader stringReader = new StringReader(inputXml);
        InputSource inputSource = new InputSource(stringReader);
        XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            return xPath.evaluate(xPathExpression, inputSource);
        } catch (XPathExpressionException e) {
            log.error("Cannot evaluate XPath expression: ${xPathExpression}. Returning null value");
            log.error(e.getMessage());
        }
        return null;
    }
}
