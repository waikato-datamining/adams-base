/*
 *   This program is free software: you can redistribute it and/or modify
 *   it under the terms of the GNU General Public License as published by
 *   the Free Software Foundation, either version 3 of the License, or
 *   (at your option) any later version.
 *
 *   This program is distributed in the hope that it will be useful,
 *   but WITHOUT ANY WARRANTY; without even the implied warranty of
 *   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *   GNU General Public License for more details.
 *
 *   You should have received a copy of the GNU General Public License
 *   along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

/*
 * DeleteDataByID.java
 * Copyright (C) 2026 University of Waikato, Hamilton, New Zealand
 */
package adams.gui.scripting;


import adams.core.Utils;
import adams.db.DataProviderWithFormat;

/**
 <!-- scriptlet-parameters-start -->
 * Action parameters:<br>
 * <pre>   delete-data &lt;comma-separated list of IDs&gt;</pre>
 * <br><br>
 <!-- scriptlet-parameters-end -->
 *
 <!-- scriptlet-description-start -->
 * Description:
 * <pre>   Deletes the record with the specified IDs from the database.</pre>
 * <br><br>
 <!-- scriptlet-description-end -->
 *
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class DeleteDataByID
  extends AbstractScriptlet {

  /** for serialization. */
  private static final long serialVersionUID = 1714520838655609203L;

  /** the action to execute. */
  public final static String ACTION = "delete-data-by-id";

  /** the separator. */
  public final static String SEPARATOR = "|";

  /**
   * Returns the action string used in the command processor.
   *
   * @return		the action string
   */
  @Override
  public String getAction() {
    return ACTION;
  }

  /**
   * Returns a one-line listing of the options of the action.
   *
   * @return		the options or null if none
   */
  @Override
  protected String getOptionsDescription() {
    return "<comma-separated list of 'ID' or 'ID" + SEPARATOR + "Format'>";
  }

  /**
   * Returns the full description of the action.
   *
   * @return		the full description
   */
  @Override
  public String getDescription() {
    return "Deletes the records with the specified 'ID' or 'ID" + SEPARATOR + "Format' from the database; "
	     + "the latter format is only supported if the data provider in use implements the "
	     + Utils.classToString(DataProviderWithFormat.class) + " interface.";
  }

  /**
   * Returns whether a data provider is necessary for this scriptlet.
   *
   * @return		true if required
   */
  @Override
  public boolean requiresDataProvider() {
    return true;
  }

  /**
   * Processes the options.
   *
   * @param options	additional/optional options for the action
   * @return		null if no error, otherwise error message
   * @throws Exception 	if something goes wrong
   */
  @Override
  protected String doProcess(String options) throws Exception {
    String[]		ids;
    int			i;
    boolean		result;
    String		id;
    String		format;
    boolean		supportsFormat;

    supportsFormat = (m_DataProvider instanceof DataProviderWithFormat);
    ids            = options.replaceAll(" ", "").split(",");
    for (i = 0; i < ids.length; i++) {
      if (isStopped())
        break;
      showStatus("Deleting record " + (i+1) + "/" + ids.length + ": " + ids[i]);
      if (supportsFormat && ids[i].contains(SEPARATOR)) {
	id     = ids[i].substring(0, ids[i].indexOf(SEPARATOR));
	format = ids[i].substring(ids[i].indexOf(SEPARATOR) + 1);
	result = ((DataProviderWithFormat) m_DataProvider).remove(id, format, false);
      }
      else {
	result = m_DataProvider.remove(ids[i], false);
      }
      if (!result)
	getLogger().severe("Error deleting record with ID: " + ids[i]);
    }

    if (isStopped())
      showStatus("Interrupted!");
    else
      showStatus("");

    return null;
  }
}
