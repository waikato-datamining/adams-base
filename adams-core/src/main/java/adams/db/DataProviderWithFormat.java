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
 * DataProviderWithFormat.java
 * Copyright (C) 2026 University of Waikato, Hamilton, New Zealand
 */

package adams.db;

import adams.data.container.DataContainer;

/**
 * Interface for data providers that support formats.
 *
 * @author fracpete (fracpete at waikato dot ac dot nz)
 */
public interface DataProviderWithFormat<T extends DataContainer>
  extends DataProvider<T> {

  /**
   * Checks whether the container exists in the database.
   *
   * @param id		the ID of the data container
   * @return		true if the container exists
   */
  public boolean exists(String id, String format);

  /**
   * Load a data container with given ID and format.
   *
   * @param id		the ID
   * @param format	the format
   * @return 		data container, or null if not found
   */
  public T load(String id, String format);

  /**
   * Removes the data container and its sample data.
   *
   * @param id		the ID of the data container
   * @param format	the format of the data container
   * @param keepReport	if true does not delete associated report
   * @return		true if no error
   */
  public boolean remove(String id, String format, boolean keepReport);
}
